package com.example.model;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class TypesOfFunctionalInterface {
    public static void main(String[] args) {
        Consumer<Integer> cmr = a -> System.out.print("The Number is" + a);
        cmr.accept(1);

        Supplier<String> sp=()->{
            return "This a very Important notice from Supplier";
        };
        String message =sp.get();
        System.out.println(message);

        Function<Integer,String> fcn=a->a==0?"Its Zero":a%2==0?"Even":"Odd";
        System.out.println(fcn.apply(1));

        Predicate<Integer> check=a->a==0?true:false;
        System.out.println(check.test(1));
    }


}
