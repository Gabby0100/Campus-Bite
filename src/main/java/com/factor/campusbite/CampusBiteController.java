package com.factor.campusbite;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class CampusBiteController {

    public record CartLine(int id, String name, double price, int qty) {}

    public record StateResponse(String studentId, double balance, double deliveryFee, double subtotal,
                                List<MenuItem> menu, List<CartLine> cart, String message, Boolean ok) {}

    private final StudentWallet wallet = new StudentWallet("STU001", 2500.00);
    private final OrderManager om = new OrderManager();

    @GetMapping("/state")
    public synchronized StateResponse state() {
        return build(null, null);
    }

    @PostMapping("/cart/add")
    public synchronized StateResponse add(@RequestParam int id) {
        MenuItem m = om.addToCart(id);
        return m == null ? build("Invalid item ID.", false) : build(m.getName() + " added to cart.", true);
    }

    @PostMapping("/cart/remove")
    public synchronized StateResponse remove(@RequestParam int id) {
        MenuItem m = om.removeOne(id);
        return m == null ? build("Item not in cart.", false) : build(m.getName() + " removed.", true);
    }

    @PostMapping("/topup")
    public synchronized StateResponse topUp(@RequestParam double amount) {
        if (!wallet.addFunds(amount)) return build("Top-up must be greater than \u20A60.", false);
        return build(String.format("\u20A6%,.2f added.", amount), true);
    }

    @PostMapping("/checkout")
    public synchronized StateResponse checkout() {
        if (om.getCart().isEmpty()) return build("Your cart is empty.", false);
        double due = om.calculateTotal() + om.getDeliveryFee();
        if (due > wallet.getBalance()) return build("Insufficient balance. Top up before checking out.", false);
        if (!wallet.deductFunds(due)) return build("Payment failed. Try again.", false);
        om.clearCart();
        return build(String.format("Payment successful! Balance: \u20A6%,.2f.", wallet.getBalance()), true);
    }

    private StateResponse build(String message, Boolean ok) {
        Map<Integer, Integer> qty = new LinkedHashMap<>();
        Map<Integer, MenuItem> byId = new HashMap<>();
        for (MenuItem m : om.getCart()) { qty.merge(m.getId(), 1, Integer::sum); byId.put(m.getId(), m); }
        List<CartLine> lines = new ArrayList<>();
        qty.forEach((id, q) -> {
            MenuItem m = byId.get(id);
            lines.add(new CartLine(id, m.getName(), m.getPrice(), q));
        });
        return new StateResponse(wallet.getStudentId(), wallet.getBalance(), om.getDeliveryFee(),
                om.calculateTotal(), List.copyOf(om.getMenu()), lines, message, ok);
    }
}
