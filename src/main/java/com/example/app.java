/*
Név: Végh Krisztián
Osztály: SZOFT II/E
Dátum: 2026-02-23
*/

package com.example;

import java.util.Scanner;

public class app {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Add meg a ló mellkas kerületét (cm): ");
        double mellkas = scanner.nextDouble();

        System.out.print("Add meg a ló hosszát (cm): ");
        double hossz = scanner.nextDouble();

        double suly = (mellkas * mellkas * hossz) / 11877;

        System.out.printf("A ló becsült súlya: %.2f kg\n", suly);

        scanner.close();
    }
}
