package lld_modules.module1.generics2;

public class Client {
    public static void main(String[] args) {
        Pair<String, Integer> pair = new Pair<>();
        pair.setFirst("Ratan");
        pair.setSecond(80);
        System.out.println(pair.getFirst() + " : " + pair.getSecond());

        Pair<String, Integer> p = Pair.of("Ratan", 80);

        Pair<Integer, Integer> pair1 = new Pair<>();
        pair1.setFirst(10);
        pair1.setSecond(20);
        System.out.println(findAvg(pair1));
        System.out.println(findAverage(pair1));

        Pair<Double, Double> pair2 = Pair.of(30.0, 20.0);
        System.out.println(findAverage(pair2));

        // Can we write a method in such a way that it can find the avg
        // of all the numeric data types.

//    Joshua Bloch (Effective Java) gave a neat mnemonic:
//    PECS = Producer Extends, Consumer Super
//    If the generic type produces values for you → use extends.
//    If the generic type consumes values from you → use super.
    }

    private static Double findAvg (Pair < Integer, Integer > pair1){
        return (pair1.getFirst() + pair1.getSecond()) / 2.0;
    }

    public static Double findAverage (Pair < ? extends Number, ? extends Number > pair){
        return (pair.getFirst().doubleValue() + pair.getSecond().doubleValue()) / 2;
    }
}

/*
User
Student extends User
Instructor extends User
TA extends User
Mentor extends User

? extends User

Animal
Mammal extends Animal
Aquatic extends Animal

Dog extends Mammal
Cat extends Mammal
Tiger extends Mammal

Fish extends Aquatic
Turtle extends Aquatic


Applicable for Dog and all of it's parent classes.
findNumberOfLegs(? super Dog)

? super Dog -> Represents that you can pass Dog and any parent class of Dog.

Bounds -

1. Upper Bounds -> extends
2. Lower Bound  -> super

 */
