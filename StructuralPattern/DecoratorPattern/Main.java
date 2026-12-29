package StructuralPattern.DecoratorPattern;

interface Beverage {
    String getDescription();
    double getCost();
}

class Coffee implements Beverage {
    @Override
    public String getDescription() {
        return "Coffee";
    }

    @Override
    public double getCost() {
        return 15000;
    }
}

abstract class BeverageDecorator implements Beverage {
    protected Beverage beverage;

    public BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public abstract String getDescription();
    public abstract double getCost();
}

class Milk extends BeverageDecorator {
    public Milk(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + " + Milk";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + 3000;
    }
}

class Chocolate extends BeverageDecorator {
    public Chocolate(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + " + Chocolate";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + 5000;
    }
}

class Caramel extends BeverageDecorator {
    public Caramel(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + " + Caramel";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + 4000;
    }
}

public class Main {
    public static void main(String[] args) {
        Beverage order = new Coffee();

        order = new Milk(order);
        order = new Chocolate(order);
        order = new Caramel(order);

        System.out.println(
            "Pesanan: " + order.getDescription()
        );

        System.out.println(
            "Total harga: Rp" + order.getCost()
        );
    }
}