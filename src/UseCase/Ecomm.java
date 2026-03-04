package UseCase;


class Ecomm {
    private int id;
    private String name;
    private double price;

    // Constructor
    Ecomm(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; 
        if (obj == null || getClass() != obj.getClass()) return false; // type-check
        Ecomm p = (Ecomm) obj;
        return this.id == p.id;
    }

    @Override
    public int hashCode() {
        return id;
    }
}



