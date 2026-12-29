package com.cvr.rechargeapp.operator;
import org.springframework.stereotype.Component;
@Component("jio")
public class JioOperator implements Operator{
    public JioOperator(){
        System.out.println("[JioOperator] created");
    }
    @Override
    public String recharge(String mobile,int amount){
        return "[Vi] recharge of "+ amount+" for Number "+mobile;
    }
}