package bill;
	public class Item {

	    int id;
	    String name;
	    double unitPrice;

	    // Constructor
	    public Item(int id, String name, double unitPrice) {
	        this.id = id;
	        this.name = name;
	        this.unitPrice = unitPrice;
	    }

	    // Getters
	    public int getId() {
	        return id;
	    }

	    public double getUnitPrice() {
	        return unitPrice;
	    }

	    public String getName() {
	        return name;
	    }
	}


