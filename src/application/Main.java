package application;

import entities.Product;
import util.ProductPredicate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Product> list = new ArrayList<>();

        list.add(new Product("Mouse pad", 40.0));
        list.add(new Product("JBL", 800.0));
        list.add(new Product("Monitor AOC 27", 1100.0));
        list.add(new Product("Bola de futebol", 80.0));

        list.removeIf(Product::nonStaticProductPredicate);

        for (Product p : list){
            System.out.println(p);
        }

        sc.close();
    }
}