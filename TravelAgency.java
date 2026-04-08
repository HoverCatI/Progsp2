package org.example;
import java.io.*;
import java.util.*;

public class TravelAgency implements Serializable {
    private List<Tour> tours = new ArrayList<>();
    private final String FILE_NAME = "tours.dat";
    private final String ADMIN_PASS = "1234";

    public void addExcursion(String name, String route, double price, int duration) {
        tours.add(new Excursion(name, route, price, duration));
        System.out.println("Excursion added.");
    }

    public void addCruise(String name, String route, double price, int duration) {
        tours.add(new Cruise(name, route, price, duration));
        System.out.println("Cruise added.");
    }

    public void addExpedition(String name, String route, double price, int duration) {
        tours.add(new Expedition(name, route, price, duration));
        System.out.println("Expedition added.");
    }

    public void viewAllTours() {
        if (tours.isEmpty()) {
            System.out.println("No tours.");
            return;
        }
        for (int i = 0; i < tours.size(); i++) {
            Tour t = tours.get(i);
            System.out.println((i+1) + ". " + t.getName() + " | " + t.getRoute() + " | " + t.getPrice() + " | " + t.getDuration() + " | " + t.getType());
        }
    }

    public void deleteTour(int index, String password) {
        if (!password.equals(ADMIN_PASS)) {
            System.out.println("Wrong password!");
            return;
        }
        if (index >= 0 && index < tours.size()) {
            System.out.println("Deleted: " + tours.get(index).getName());
            tours.remove(index);
        } else {
            System.out.println("Invalid index.");
        }
    }

    public void editTour(int index, String route, double price, String password) {
        if (!password.equals(ADMIN_PASS)) {
            System.out.println("Wrong password!");
            return;
        }
        if (index >= 0 && index < tours.size()) {
            if (route != null && !route.isEmpty()) tours.get(index).setRoute(route);
            if (price > 0) tours.get(index).setPrice(price);
            System.out.println("Tour updated.");
        } else {
            System.out.println("Invalid index.");
        }
    }

    public void searchByName(String name) {
        boolean found = false;
        for (Tour t : tours) {
            if (t.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(t.getName() + " | " + t.getRoute() + " | " + t.getPrice() + " | " + t.getDuration());
                found = true;
            }
        }
        if (!found) System.out.println("Not found.");
    }

    public void searchByRoute(String route) {
        boolean found = false;
        for (Tour t : tours) {
            if (t.getRoute().toLowerCase().contains(route.toLowerCase())) {
                System.out.println(t.getName() + " | " + t.getRoute() + " | " + t.getPrice() + " | " + t.getDuration());
                found = true;
            }
        }
        if (!found) System.out.println("Not found.");
    }

    public void filterByType(String type) {
        boolean found = false;
        for (Tour t : tours) {
            if (t.getType().toLowerCase().equals(type.toLowerCase())) {
                System.out.println(t.getName() + " | " + t.getRoute() + " | " + t.getPrice() + " | " + t.getDuration());
                found = true;
            }
        }
        if (!found) System.out.println("No tours of type " + type);
    }

    public void filterByPrice(double maxPrice) {
        boolean found = false;
        for (Tour t : tours) {
            if (t.getPrice() <= maxPrice) {
                System.out.println(t.getName() + " | " + t.getRoute() + " | " + t.getPrice() + " | " + t.getDuration());
                found = true;
            }
        }
        if (!found) System.out.println("No tours with price <= " + maxPrice);
    }

    public void filterByDuration(int maxDays) {
        boolean found = false;
        for (Tour t : tours) {
            if (t.getDuration() <= maxDays) {
                System.out.println(t.getName() + " | " + t.getRoute() + " | " + t.getPrice() + " | " + t.getDuration());
                found = true;
            }
        }
        if (!found) System.out.println("No tours with duration <= " + maxDays);
    }

    public void sortByName() {
        tours.sort(Comparator.comparing(Tour::getName));
    }

    public void sortByPrice() {
        tours.sort(Comparator.comparingDouble(Tour::getPrice));
    }

    public void showStatistics() {
        int exc = 0, cru = 0, exp = 0;
        for (Tour t : tours) {
            if (t instanceof Excursion) exc++;
            else if (t instanceof Cruise) cru++;
            else if (t instanceof Expedition) exp++;
        }
        System.out.println("Excursions: " + exc + ", Cruises: " + cru + ", Expeditions: " + exp + ", Total: " + tours.size());
    }

    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(tours);
            System.out.println("Saved to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Save error: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadFromFile() {
        File f = new File(FILE_NAME);
        if (!f.exists()) {
            System.out.println("No saved data. Starting fresh.");
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            tours = (List<Tour>) ois.readObject();
            System.out.println("Loaded " + tours.size() + " tours from " + FILE_NAME);
        } catch (Exception e) {
            System.out.println("Load error: " + e.getMessage());
        }
    }
}