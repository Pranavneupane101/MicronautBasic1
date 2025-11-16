package com.example.model;

public class ImplementationB {
    public static void main(String[] args) {
        functionalInter obj = new functionalInter() {
            @Override
            public void add(int a,int b) {
                System.out.println(a+b);
            }
        };
        obj.add(1,2);
        functionalInter obj2 = (a,b)-> System.out.println(a-b);
        obj2.add(2,1);

    }
}
