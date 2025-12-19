package edu.mce.prithika.mobileshop.utils;

import edu.mce.prithika.mobileshop.models.Mobile;

import java.util.function.Predicate;

public class PriceFilter implements Predicate<Mobile> {
    private double price;
    public PriceFilter(double price){
        this.price=price;
    }
    @Override
    public boolean test(Mobile mobile) {
        return !(mobile.getPrice() > price);
    }
}
