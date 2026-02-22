package com.allobank.finance.util;
import com.allobank.finance.exception.DataNullException;

public class CalculatorUtil {
    public static Double count(String username){
        if(username == null){throw new DataNullException("username cannot be null");}
        long sum = 0L;
        for (char c : username.toLowerCase().toCharArray()) {
            sum += (int) c;
        }
        return (sum % 1000) / 100000.0;
    }
}
