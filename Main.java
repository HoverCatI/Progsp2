package org.example;  // если используете пакет, иначе удалите

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TravelAgency agency = new TravelAgency();
        agency.loadFromFile();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add Excursion 2.Add Cruise 3.Add Expedition 4.View 5.Delete 6.Edit");
            System.out.println("7.SearchByName 8.SearchByRoute 9.FilterByType 10.FilterByPrice");
            System.out.println("11.FilterByDuration 12.SortByName 13.SortByPrice 14.Statistics 15.Save 16.Exit");
            System.out.print("Choice: ");
            int c = sc.nextInt();
            sc.nextLine();

            switch (c) {
                case 1:
                    System.out.print("Name: "); String n1 = sc.nextLine();
                    System.out.print("Route: "); String r1 = sc.nextLine();
                    System.out.print("Price: "); double p1 = sc.nextDouble();
                    System.out.print("Duration: "); int d1 = sc.nextInt();
                    agency.addExcursion(n1, r1, p1, d1);
                    break;
                case 2:
                    System.out.print("Name: "); String n2 = sc.nextLine();
                    System.out.print("Route: "); String r2 = sc.nextLine();
                    System.out.print("Price: "); double p2 = sc.nextDouble();
                    System.out.print("Duration: "); int d2 = sc.nextInt();
                    agency.addCruise(n2, r2, p2, d2);
                    break;
                case 3:
                    System.out.print("Name: "); String n3 = sc.nextLine();
                    System.out.print("Route: "); String r3 = sc.nextLine();
                    System.out.print("Price: "); double p3 = sc.nextDouble();
                    System.out.print("Duration: "); int d3 = sc.nextInt();
                    agency.addExpedition(n3, r3, p3, d3);
                    break;
                case 4:
                    agency.viewAllTours();
                    break;
                case 5:
                    agency.viewAllTours();
                    System.out.print("Number: "); int idx = sc.nextInt() - 1; sc.nextLine();
                    System.out.print("Password: "); String pass = sc.nextLine();
                    agency.deleteTour(idx, pass);
                    break;
                case 6:
                    agency.viewAllTours();
                    System.out.print("Number: "); int idx2 = sc.nextInt() - 1; sc.nextLine();
                    System.out.print("New route: "); String route = sc.nextLine();
                    System.out.print("New price: "); double price = sc.nextDouble(); sc.nextLine();
                    System.out.print("Password: "); String pass2 = sc.nextLine();
                    agency.editTour(idx2, route, price, pass2);
                    break;
                case 7:
                    System.out.print("Name: "); String sn = sc.nextLine();
                    agency.searchByName(sn);
                    break;
                case 8:
                    System.out.print("Route: "); String sr = sc.nextLine();
                    agency.searchByRoute(sr);
                    break;
                case 9:
                    System.out.print("Type (Excursion/Cruise/Expedition): "); String t = sc.nextLine();
                    agency.filterByType(t);
                    break;
                case 10:
                    System.out.print("Max price: "); double mp = sc.nextDouble();
                    agency.filterByPrice(mp);
                    break;
                case 11:
                    System.out.print("Max days: "); int md = sc.nextInt();
                    agency.filterByDuration(md);
                    break;
                case 12:
                    agency.sortByName();
                    System.out.println("Sorted by name.");
                    break;
                case 13:
                    agency.sortByPrice();
                    System.out.println("Sorted by price.");
                    break;
                case 14:
                    agency.showStatistics();
                    break;
                case 15:
                    agency.saveToFile();
                    break;
                case 16:
                    agency.saveToFile();
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}