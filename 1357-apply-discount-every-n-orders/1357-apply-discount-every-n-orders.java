class Cashier {
    private final int n;
    private final int discount;
    private final int[] products;
    private final int[] prices;
    int count = 0;
    private final HashMap<Integer, Integer> map = new HashMap();

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;
        

        for (int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }

    }

    public double getBill(int[] product, int[] amount) {
        double bill = 0;

        for (int i = 0; i < product.length; i++) {
            bill += map.get(product[i]) * amount[i];
        }

        count++;

        if (count == n) {
            count = 0;
            bill -= (bill / 100.0) * discount;
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */