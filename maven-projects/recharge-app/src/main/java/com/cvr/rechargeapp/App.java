package com.cvr.rechargeapp;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.cvr.rechargeapp.config.AppConfig;
import com.cvr.rechargeapp.model.Customer;
import com.cvr.rechargeapp.service.RechargeService;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        try(AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class)){
            RechargeService service=context.getBean(RechargeService.class);
            System.out.println(service.recharge("jio",new Customer("customer-1","9898989898"),299));
            System.out.println(service.recharge("airtel",new Customer("customer-2","8796879687"),599));
        }
    }
}
