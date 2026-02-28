class Waiter {

    static void takeOrder() {
        System.out.println("Waiter is taking the order.");
        OrderSystem.sendToKitchen();
    }
}