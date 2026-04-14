package com.rambo.SivangasAgency.service;

import com.rambo.SivangasAgency.model.*;
import com.rambo.SivangasAgency.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class AdminService {
    private final CustomerRepository customerRepository;
    private final PurchaseRepo purchaseRepo;
    private final StockRepo stockRepo;
    private final AmountRepo amountRepo;
    private final NewOrderRepo newOrderRepo;
    private final CustomerStockRepo customerStockRepo;
    private final CollectionRepo collectionRepo;
    private final CustomerOutStandingRepo customerOutStandingRepo;

    public AdminService(CustomerRepository customerRepository, PurchaseRepo purchaseRepo, StockRepo stockRepo, AmountRepo amountRepo, NewOrderRepo newOrderRepo, CustomerStockRepo customerStockRepo, CollectionRepo collectionRepo, CustomerOutStandingRepo customerOutStandingRepo) {
        this.customerRepository = customerRepository;
        this.purchaseRepo = purchaseRepo;
        this.stockRepo = stockRepo;
        this.amountRepo = amountRepo;
        this.newOrderRepo = newOrderRepo;
        this.customerStockRepo = customerStockRepo;
        this.collectionRepo = collectionRepo;
        this.customerOutStandingRepo = customerOutStandingRepo;
    }

    public Response addCustomer(Customer request) {
        Customer customer = new Customer();
        customer.setName(request.getName());
        customer.setPhone(request.getPhone());
        customer.setGstin(request.getGstin());
        customer.setBuildingNumber(request.getBuildingNumber());
        customer.setArea(request.getArea());
        customer.setPinCode(request.getPinCode());
        customer.setCity(request.getCity());
        customer.setState(request.getState());
        customerRepository.save(customer);
        CustomerOutStanding customerOutStanding = new CustomerOutStanding();
        customerOutStanding.setCustomer(customer);
        customerOutStanding.setReceived_amount(0);
        customerOutStanding.setOutStanding_amount(0);
        customerOutStandingRepo.save(customerOutStanding);
        CustomerStock customerStock = new CustomerStock();
        customerStock.setCustomer(customer);
        customerStock.setCylinder_gave(0);
        customerStock.setCylinder_got(0);
        customerStock.setCylinder_inHand(0);
        customerStockRepo.save(customerStock);
        return new Response("Customer Added", "Success");
    }

    public Response addStock(AddStock request) {
        AddStock addStock = new AddStock();
        addStock.setCylinder_quantity(request.getCylinder_quantity());
        addStock.setEmpty_cylinder(request.getEmpty_cylinder());
        addStock.setDate(request.getDate());
        purchaseRepo.save(addStock);
        Stock stock = stockRepo.findById(1).orElseThrow();
        stock.setEmptyCylinder(stock.getEmptyCylinder() - request.getCylinder_quantity());
        if(stock.getEmptyCylinder()<0){
            stock.setEmptyCylinder(0);
        }
        stock.setFullCylinder(stock.getFullCylinder() + request.getCylinder_quantity());
        stockRepo.save(stock);
        return new Response("Stock Added", "Success");
    }

    public Response newOrder(NewOrder request) {
        NewOrder newOrder = new NewOrder();
        newOrder.setCylinder_you_gave(request.getCylinder_you_gave());
        newOrder.setCylinder_you_got(request.getCylinder_you_got());
        LocalDate date = LocalDate.now();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        newOrder.setDate(date.format(dateTimeFormatter));
        Customer customer = customerRepository.findById(request.getCustomer().getId()).orElseThrow();
        newOrder.setCustomer(customer);
        if (customerStockRepo.findByCustomer_id(customer.getId()).isPresent()) {
            Stock stock = stockRepo.findById(1).orElseThrow();
            stock.setEmptyCylinder(stock.getEmptyCylinder() + request.getCylinder_you_got());
            stock.setFullCylinder(stock.getFullCylinder() - request.getCylinder_you_gave());
            stockRepo.save(stock);
            CustomerStock customerStock = customerStockRepo.findByCustomer_id(customer.getId()).orElseThrow();
            customerStock.setCylinder_inHand(request.getCylinder_you_gave() + customerStock.getCylinder_inHand() - request.getCylinder_you_got());
            customerStock.setCylinder_gave(request.getCylinder_you_gave() /*+ customerStock.getCylinder_gave() - request.getCylinder_you_got()*/);
            customerStock.setCylinder_got(request.getCylinder_you_got());
            newOrder.setCylinder_in_hand(customerStock.getCylinder_inHand());
            customerStockRepo.save(customerStock);
        } else {
            CustomerStock customerStock = new CustomerStock();
            customerStock.setCustomer(customer);
            customerStock.setCylinder_gave(request.getCylinder_you_gave());
            customerStock.setCylinder_got(request.getCylinder_you_got());
            customerStock.setCylinder_inHand(request.getCylinder_you_gave());
            customerStockRepo.save(customerStock);
        }
        newOrderRepo.save(newOrder);
        return new Response("Order Created", "Success");

    }

    public Response youGave(Collection request) {
        Customer customer = customerRepository.findById(request.getCustomer_id()).orElseThrow();
        Collection collection = new Collection();
        Amount amount = amountRepo.findById(1).orElseThrow();

        collection.setCustomer(customer);
        LocalDate date = LocalDate.now();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        collection.setDate(date.format(dateTimeFormatter));
        if (customerOutStandingRepo.findByCustomer_id(request.getCustomer_id()).isPresent()) {
            CustomerOutStanding customerOutStanding = customerOutStandingRepo.findByCustomer_id(request.getCustomer_id()).orElseThrow();
            if (request.getOutStanding_amount() != 0) {
                customerOutStanding.setOutStanding_amount(customerOutStanding.getOutStanding_amount() + request.getOutStanding_amount());
            }
            if (request.getReceived_amount() != 0) {
                customerOutStanding.setReceived_amount(customerOutStanding.getReceived_amount() + request.getReceived_amount());
                customerOutStanding.setOutStanding_amount(customerOutStanding.getOutStanding_amount() - request.getReceived_amount());
                if (customerOutStanding.getOutStanding_amount() < 0) {
                    customerOutStanding.setOutStanding_amount(0);
                }
            }
            customerOutStandingRepo.save(customerOutStanding);
        } else {
            CustomerOutStanding customerOutStanding = new CustomerOutStanding();
            customerOutStanding.setCustomer(customer);
            if (request.getOutStanding_amount() != 0) {
                customerOutStanding.setOutStanding_amount(request.getOutStanding_amount());
            } else {
                customerOutStanding.setOutStanding_amount(0);
            }
            if (request.getReceived_amount() != 0) {
                customerOutStanding.setReceived_amount(request.getReceived_amount());
            } else {
                customerOutStanding.setReceived_amount(0);
            }
            customerOutStandingRepo.save(customerOutStanding);
        }
        if (request.getOutStanding_amount() != 0) {
            amount.setOutStanding_amount(request.getOutStanding_amount() + amount.getOutStanding_amount());
            collection.setOutStanding_amount(request.getOutStanding_amount());
        } else {
            collection.setOutStanding_amount(0);
        }
        if (request.getReceived_amount() != 0) {
            amount.setReceived_amount(request.getReceived_amount() + amount.getReceived_amount());
            if (amount.getOutStanding_amount() != 0) {
                List<CustomerOutStanding>customerOutStandings=customerOutStandingRepo.findAll();
                long value = 0L;
                for(CustomerOutStanding customerOutStanding:customerOutStandings){
                    value+=customerOutStanding.getOutStanding_amount();
                }
                amount.setOutStanding_amount(value);
                if (amount.getOutStanding_amount() < 0) {
                    amount.setOutStanding_amount(0);
                }
            }
            collection.setReceived_amount(request.getReceived_amount());
        } else {
            collection.setReceived_amount(0);
        }
        collectionRepo.save(collection);

        return new Response("Collection Added", "Success");

    }

    public GetAccounts getAccounts() {
        Amount amount = amountRepo.findById(1).orElseThrow();
        List<CustomerOutStanding> customerOutStanding = customerOutStandingRepo.findAll();
        GetAccounts getAccounts = new GetAccounts();
        List<CustomerDetails> customerDetailsList = new ArrayList<CustomerDetails>();
        getAccounts.setReceived_amount(String.valueOf(amount.getReceived_amount()));
        getAccounts.setOutstanding_amount(String.valueOf(amount.getOutStanding_amount()));
        for (CustomerOutStanding customer : customerOutStanding) {
            Collection collection = collectionRepo.findFirstByCustomer_idOrderByCreatedAtDesc(customer.getCustomer().getId());
            Customer customer1 = customerRepository.findById(customer.getCustomer().getId()).orElseThrow();
            CustomerDetails customerDetails = new CustomerDetails();
            customerDetails.setId(customer1.getId());
            customerDetails.setStoreName(customer1.getName());
            customerDetails.setArea(customer1.getArea());
            customerDetails.setCity(customer1.getCity());
            customerDetails.setOutstandingAmount(String.valueOf(customer.getOutStanding_amount()));
            customerDetails.setReceivedAmount(String.valueOf(customer.getReceived_amount()));
            if (collection != null) {
                customerDetails.setLastPurchaseDate(collection.getDate());
            }
            List<CustomerDetails.CustomerCollection> customerCollection = new ArrayList<CustomerDetails.CustomerCollection>();

            List<Collection> collectionList = collectionRepo.findAllByCustomerId(customer.getCustomer().getId());
            for (Collection collection1 : collectionList) {
                CustomerDetails.CustomerCollection customerCollection1 = new CustomerDetails.CustomerCollection();

                customerCollection1.setCollectionTime(changeTimeFormat(collection1.getCreate()));
                customerCollection1.setReceivedAmount(String.valueOf(collection1.getReceived_amount()));
                customerCollection1.setOutStandingAmount(String.valueOf(collection1.getOutStanding_amount()));
                customerCollection.add(customerCollection1);
            }
            customerDetails.setCustomerCollectionList(customerCollection);

            customerDetailsList.add(customerDetails);
        }
        getAccounts.setCustomerDetails(customerDetailsList);
        return getAccounts;
    }

    public Inventory inventory() {
        Inventory inventory = new Inventory();
        List<CustomerStockDetails> stockDetailsList = new ArrayList<>();
        Stock stock = stockRepo.findById(1).orElseThrow();
        inventory.setEmpty_cylinder(stock.getEmptyCylinder());
        inventory.setFull_cylinder(stock.getFullCylinder());

        List<CustomerStock> customerStocks = customerStockRepo.findAll();
        for (CustomerStock customerStock : customerStocks) {
            NewOrder newOrder = newOrderRepo.findFirstByCustomer_idOrderByCreatedAtDesc(customerStock.getCustomer().getId());
            Customer customer = customerRepository.findById(customerStock.getCustomer().getId()).orElseThrow();
            CustomerStockDetails customerStockDetails = new CustomerStockDetails();
            customerStockDetails.setId(customer.getId());
            customerStockDetails.setCustomer_name(customer.getName());
            customerStockDetails.setArea(customer.getArea());
            customerStockDetails.setCity(customer.getCity());
            customerStockDetails.setCylinder_gave(customerStock.getCylinder_gave());
            customerStockDetails.setCylinder_got(customerStock.getCylinder_got());
            customerStockDetails.setCylinder_inHand(customerStock.getCylinder_inHand());
            if (newOrder != null) {
                customerStockDetails.setLastPurchaseDate(newOrder.getDate());

            }
            List<NewOrder> newOrders = newOrderRepo.findAllByCustomerId(customerStock.getCustomer().getId());
            List<CustomerSalesDetails> customerSalesDetailsList = new ArrayList<>();

            for (NewOrder newOrder1 : newOrders) {
                CustomerSalesDetails customerSalesDetails = new CustomerSalesDetails();
                customerSalesDetails.setSalesTime(changeTimeFormat(newOrder1.getCreate()));
                customerSalesDetails.setCylinder_gave(newOrder1.getCylinder_you_gave());
                customerSalesDetails.setCylinder_got(newOrder1.getCylinder_you_got());
                customerSalesDetails.setCylinder_inHand(newOrder1.getCylinder_in_hand());
                customerSalesDetailsList.add(customerSalesDetails);
            }
            customerStockDetails.setCustomerSalesDetailsList(customerSalesDetailsList);
            stockDetailsList.add(customerStockDetails);
        }
        inventory.setStockDetailsList(stockDetailsList);
        return inventory;
    }

    private String changeTimeFormat(String timestamp) {
        LocalDateTime dateTime = LocalDateTime.parse(timestamp, DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSSSS"));

        return dateTime.format(DateTimeFormatter.ofPattern("dd-MMMM-yyyy, hh:mm a"));
    }

    public List<AllCollectionReport> allCollectionReport(LocalDateTime startDate, LocalDateTime endDate) {
        List<AllCollectionReport> allCollectionReportList = new ArrayList<>();
        List<Collection> collectionList;
        if (startDate == null || endDate == null) {
            collectionList = collectionRepo.findAll();

        } else {
            collectionList = collectionRepo.date(startDate, endDate);
        }
        //List<Collection> collectionList=collectionRepo.findAll();
        for (Collection collection : collectionList) {
            AllCollectionReport allCollectionReport = new AllCollectionReport();
            Customer customer = customerRepository.findById(collection.getCustomer().getId()).orElseThrow();
            allCollectionReport.setDate(collection.getDate());
            allCollectionReport.setCustomerName(customer.getName());
            allCollectionReport.setReceivedAmount(String.valueOf(collection.getReceived_amount()));
            allCollectionReport.setOutStandingAmount(String.valueOf(collection.getOutStanding_amount()));
            allCollectionReportList.add(allCollectionReport);
        }
        return allCollectionReportList;
    }

    public List<AllInventoryReport> allInventoryReport(LocalDateTime startDate, LocalDateTime endDate) {
        List<AllInventoryReport>allInventoryReportList=new ArrayList<>();
        List<NewOrder> newOrderList;
        if (startDate == null || endDate == null) {
            newOrderList = newOrderRepo.findAll();

        } else {
            newOrderList = newOrderRepo.date(startDate, endDate);
        }
        //List<Collection> collectionList=collectionRepo.findAll();
        for (NewOrder newOrder : newOrderList) {
            AllInventoryReport allInventoryReport=new AllInventoryReport();
            Customer customer = customerRepository.findById(newOrder.getCustomer().getId()).orElseThrow();
            allInventoryReport.setDate(newOrder.getDate());
            allInventoryReport.setCustomerName(customer.getName());
            allInventoryReport.setEmptyCylinder(newOrder.getCylinder_you_got());
            allInventoryReport.setFullCylinder(newOrder.getCylinder_you_gave());
            allInventoryReport.setInHandCylinder(newOrder.getCylinder_in_hand());
            allInventoryReportList.add(allInventoryReport);
        }
        return allInventoryReportList;
    }
}
