package com.cvr.rechargeapp.service;

import java.util.Map;
import java.util.TreeMap;

import org.springframework.stereotype.Service;

import com.cvr.rechargeapp.model.Customer;
import com.cvr.rechargeapp.operator.Operator;
@Service
public class RechargeService{
    private Map<String,Operator> operators;
    public RechargeService(Map<String,Operator> operators){
        this.operators=new TreeMap<>(operators);
        System.out.println("Recharge Service initiated with operators: "+this.operators.keySet());

    }
    public String recharge(String operatorName, Customer customer,int amount){
        Operator operator=operators.get(operatorName);
        if(operator==null){
            throw new IllegalArgumentException("Operator not found");
        }
        return operator.recharge(customer.getName(),amount);
    }
}