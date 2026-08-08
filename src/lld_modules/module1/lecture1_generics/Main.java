package lld_modules.module1.lecture1_generics;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.DoubleBinaryOperator;

public class Main {
    public static void main(String[] args){
        Pair<Double, Double> pair1 = new Pair<>();
        pair1.setFirst(1.2345);
        pair1.setSecond(2.34567);

        Pair<String,String> pair2 = new Pair<>();
        pair2.setFirst("Yashasvi");
        pair2.setSecond("Gupta");

        //Raw types
        Pair pair3 = new Pair();
        pair3.setFirst("Scaler");
        pair3.setSecond("3.45467");
        //String value = (String) pair3.getSecond();

//        Pair<int, int> pair = new Pair<int, int>(); Not Possible

        List<Integer> list1 = new ArrayList<>();
        List<Double> list2 = new ArrayList<>();

       List<Pair<Double, Double>> pairs = new ArrayList<>();

       //Before java 5
        //key - object
        // value - object
        HashMap hashMap = new HashMap();
        hashMap.put(10,20);
        hashMap.put("Scaler", "Bangalore");

        //After java5 Generics were Introduced
        HashMap<Integer, Integer> hm = new HashMap<>();

        //Why Raw Types are still supported by Java even if they can
        //cause RTE at some point.
        //To support the codes written before Java 5 version.
        //Backward Compatibility.

        //static method - Class level method.
        // A method that can be called without an object of the class.
        // Pair.doSomething();

        pair1.doSomething("Happy");
        pair3.doSomething2(20, 10);

    }
}
