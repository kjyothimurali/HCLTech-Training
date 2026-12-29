package com.cvr.rechargeapp.operator;
import org.springframework.stereotype.Component;
@Component("airtel")
public class AirtelOperator implements Operator{
    public AirtelOperator(){
        System.out.println("[AirtelOperator] created");
    }
    @Override
    public String recharge(String mobile,int amount){
        return "[Aritel] recharge of "+ amount+" for Number "+mobile;
    }
}