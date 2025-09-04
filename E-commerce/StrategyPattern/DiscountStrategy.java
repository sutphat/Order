package StrategyPattern;
import DataModels.*;
public interface DiscountStrategy {
    /**
    interface สำหรับส่วนลด
     */
     double applyDiscount(Order order);
    

    
}
