package com.example.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Stream1 {


    public static void main(String[] args) {
        List<Integer> numList=new ArrayList<>();
        numList.add(1);
        numList.add(20);
        numList.add(10);
        numList.add(5);
        numList.add(7);
        numList.add(430);

       List<Integer> operatedList= numList.stream().filter((Integer n)->n>10).sorted().toList();
        Stream.Builder<Integer> streamBuilder= Stream.builder();
        streamBuilder.add(1000).add(2000).add(3000).add(4000).add(5000);
        Stream<Integer> numStream=streamBuilder.build();


        Stream<Integer> intStream=Stream.of(1,2,3,4,5,6);
        Integer []numArray={1,2,3,4,5,6};
        Stream<Integer> inteStream= Arrays.stream(numArray);

        List<List<String>> listofSentences=new ArrayList<>();
        listofSentences.add(Arrays.asList("apple","banana"));
        listofSentences.add(Arrays.asList("watermelon","papaya"));
        Stream<String> sentence=listofSentences.stream().flatMap((List<String> sent)->sent.stream());


    }
}
