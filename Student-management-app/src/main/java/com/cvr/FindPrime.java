package com.cvr;

public class FindPrime {
    public boolean isPrime(int n){
        if(n<0){
            throw new IllegalArgumentException("Number can not be negative.");

        }
        if(n==0 || n==1)return false;
        for(int i=2;i<=n/i;i++){
            if(n%i==0)return false;
        }
        return true;
    }
}
