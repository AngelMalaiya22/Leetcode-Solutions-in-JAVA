class Cashier {
    private int n;
    private int discount;
    private int customerCount;
    private int[] productPrices;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customerCount = 0;
        
        // Constraints state 1 <= products[i] <= 200
        this.productPrices = new int[201];
        for (int i = 0; i < products.length; i++) {
            productPrices[products[i]] = prices[i];
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        customerCount++;
        double totalBill = 0;
        
        for (int i = 0; i < product.length; i++) {
            totalBill += productPrices[product[i]] * amount[i];
        }
        
        if (customerCount % n == 0) {
            totalBill = totalBill * ((100.0 - discount) / 100.0);
        }
        
        return totalBill;
    }
}
/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */