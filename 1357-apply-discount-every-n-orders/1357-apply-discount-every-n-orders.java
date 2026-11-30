class Cashier {
    HashMap<Integer,Integer> map;
    int cnt = 0;
    int discount;
    int n;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        map = new HashMap<>();
        for(int i = 0; i < products.length; i++){
            map.put(products[i],prices[i]);
        }
        this.discount = discount;
        this.n = n;
    }
    
    public double getBill(int[] product, int[] amount) {
        cnt++;
        double bill = 0;
        for(int i = 0; i < product.length; i++){
            bill += map.get(product[i]) * amount[i];
        }
        if(cnt % n == 0){
            bill = bill * ((100 - discount)/100.0);
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */