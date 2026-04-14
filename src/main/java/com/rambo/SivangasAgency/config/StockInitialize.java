package com.rambo.SivangasAgency.config;

import com.rambo.SivangasAgency.model.Amount;
import com.rambo.SivangasAgency.repository.AmountRepo;
import com.rambo.SivangasAgency.repository.StockRepo;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class StockInitialize implements ApplicationRunner {
    private final StockRepo stockRepo;
    private final AmountRepo amountRepo;

    public StockInitialize(StockRepo stockRepo, AmountRepo amountRepo) {
        this.stockRepo = stockRepo;
        this.amountRepo = amountRepo;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        if(stockRepo.count()==0){
            com.rambo.SivangasAgency.model.Stock stock1=new com.rambo.SivangasAgency.model.Stock();
            stock1.setFullCylinder(0);
            stock1.setEmptyCylinder(0);
            stockRepo.save(stock1);
        } if(amountRepo.count()==0){
           Amount amount=new Amount();
            amountRepo.save(amount);
        }
    }
}
