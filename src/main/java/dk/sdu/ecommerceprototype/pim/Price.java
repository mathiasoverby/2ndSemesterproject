package dk.sdu.ecommerceprototype.pim;

class Price {
    private double basePrice;
    private double discount;

    public Price(double basePrice, double discount) {
        this.basePrice = basePrice;
        if (discount < 100 && discount >= 0) {
            this.discount = discount;
        } else {
            System.out.println("Discount cannot be more than 100 nor less than 0. Discount has not been set.");
        }
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getPrice() {
        return basePrice*discount;
    }
}
