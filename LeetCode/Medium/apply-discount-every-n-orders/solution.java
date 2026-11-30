class Cashier {
    private final int n;
    private final double discountFactor;
    private final int[] priceMap;
    private int count;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discountFactor = (100 - discount) * 0.01;
        this.priceMap = new int[201];
        this.count = 0;
        for (int i = 0; i<products.length ; i++){
            priceMap[products[i]]=prices[i];
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        long subtotal = 0; 
        for (int i =0; i<product.length; i++){
            subtotal += (long) priceMap[product[i]] * amount[i];
        }
        count++;
        if (count == n){
            count = 0;
            return subtotal * discountFactor;
        }
        return subtotal;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */