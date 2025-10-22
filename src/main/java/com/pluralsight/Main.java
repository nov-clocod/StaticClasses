package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        String name1 = NameFormatter.format("Dr", "Mel", "B", "Johnson", "PhD");
        System.out.println(name1);

        String name2 = NameFormatter.format("Angela", "Nolez");
        System.out.println(name2);

        String name3 = NameFormatter.format("Keith Langhorne");
        System.out.println(name3);
    }
}
