package view;
import java.util.Scanner;

import controller.OpController;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OpController op = new OpController();
        int n = sc.nextInt();
        System.out.println(op.soma(n));
    }
}