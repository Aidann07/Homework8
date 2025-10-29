interface Beverage {
    String getDescription();
    double getCost();
}
class Espresso implements Beverage {
    @Override
    public String getDescription() {
        return "Эспрессо";
    }

    @Override
    public double getCost() {
        return 800;
    }
}

class Tea implements Beverage {
    @Override
    public String getDescription() {
        return "Шай";
    }

    @Override
    public double getCost() {
        return 500;
    }
}

class Latte implements Beverage {
    @Override
    public String getDescription() {
        return "Латте";
    }

    @Override
    public double getCost() {
        return 1000;
    }
}

class Mocha implements Beverage {
    @Override
    public String getDescription() {
        return "Мокко";
    }

    @Override
    public double getCost() {
        return 1100;
    }
}
abstract class BeverageDecorator implements Beverage {
    protected Beverage beverage;

    public BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public String getDescription() {
        return beverage.getDescription();
    }

    public double getCost() {
        return beverage.getCost();
    }
}
class Milk extends BeverageDecorator {
    public Milk(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", сүт";
    }

    public double getCost() {
        return beverage.getCost() + 200;
    }
}

class Sugar extends BeverageDecorator {
    public Sugar(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", қант";
    }

    public double getCost() {
        return beverage.getCost() + 100;
    }
}

class WhippedCream extends BeverageDecorator {
    public WhippedCream(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", кілегей";
    }

    public double getCost() {
        return beverage.getCost() + 300;
    }
}

class Syrup extends BeverageDecorator {
    public Syrup(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", сироп";
    }

    public double getCost() {
        return beverage.getCost() + 250;
    }
}
public class Main {
    public static void main(String[] args) {
        Beverage order = new Espresso();
        order = new Milk(order);
        order = new Sugar(order);
        order = new WhippedCream(order);

        System.out.println("Тапсырыс: " + order.getDescription());
        System.out.println("Жалпы баға: " + order.getCost() + " тг");

        Beverage teaOrder = new Tea();
        teaOrder = new Syrup(teaOrder);
        teaOrder = new Milk(teaOrder);

        System.out.println("\nТапсырыс: " + teaOrder.getDescription());
        System.out.println("Жалпы баға: " + teaOrder.getCost() + " тг");
    }
}
