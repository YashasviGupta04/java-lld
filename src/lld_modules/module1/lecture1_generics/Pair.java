package lld_modules.module1.lecture1_generics;

import java.util.List;

public class Pair<V,S> {
    V first;
    S second;

    public V getFirst(){
        return first;
    }

    public S getSecond(){
        return second;
    }

    public void setFirst(V first){
        this.first = first;
    }

    public void setSecond(S second){
        this.second= second;
    }

    public static <T> List<T> doSomethingUsingStatic(T first){
      return null;
    }

    //Generic static method
    public static <T> void doSomething(T first){
        //whatever is the datatype of T using object creation that will be honoured
      System.out.println(first);
    }

    public static <X,V> X doSomething2(X attr1, V attr2){
        return attr1;
    }
    //Pair.doSomething()
    //? extends Animal

    //<X> defines that this is generic

}
