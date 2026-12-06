package com.factor.campusbite;

import java.util.ArrayList;
import java.util.List;

public class OrderManager {
    private static final double DELIVERY_FEE = 200.00;
    private final List<MenuItem> menu = new ArrayList<>();
    private final List<MenuItem> cart = new ArrayList<>();

    public OrderManager() {
        menu.add(new MenuItem(1, "Jollof Rice & Chicken", 1500.00, "Meal"));
        menu.add(new MenuItem(2, "Plantain Sides", 400.00, "Snack"));
        menu.add(new MenuItem(3, "Chilled Soft Drink", 300.00, "Drink"));
        menu.add(new MenuItem(4, "Fried Rice & Beef", 1600.00, "Meal"));
        menu.add(new MenuItem(5, "Meat Pie", 350.00, "Snack"));
        menu.add(new MenuItem(6, "Bottled Water", 200.00, "Drink"));
    }

    public double getDeliveryFee() { return DELIVERY_FEE; }
    public List<MenuItem> getMenu() { return menu; }
    public List<MenuItem> getCart() { return cart; }

    public MenuItem addToCart(int id) {
        for (MenuItem m : menu) if (m.getId() == id) { cart.add(m); return m; }
        return null;
    }
    public MenuItem removeOne(int id) {
        for (int i = 0; i < cart.size(); i++)
            if (cart.get(i).getId() == id) return cart.remove(i);
        return null;
    }
    public double calculateTotal() {
        double t = 0;
        for (MenuItem m : cart) t += m.getPrice();
        return t;
    }
    public void clearCart() { cart.clear(); }
}
