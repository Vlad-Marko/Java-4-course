package druzhytskyi3.app.src.main.java.org.druzhytskyi3;

import org.druzhytskyi3.CoffeeDrink;

public class Latte extends CoffeeDrink {


    private int milkVolumeMl;


    public Latte(String name, int volumeMl, double price, int temperatureC, int milkVolumeMl) {
        super(name, volumeMl, price, temperatureC);
        setMilkVolumeMl(milkVolumeMl);
    }

    public int getMilkVolumeMl() {
        return milkVolumeMl;
    }

    public void setMilkVolumeMl(int milkVolumeMl) {
        if (milkVolumeMl >= 0){
            this.milkVolumeMl = milkVolumeMl;
        }

    }

    @Override
    public String getDescription(){

        return super.getDescription() + "\nОб'єм молока: " + getMilkVolumeMl() + "мл";
    }
    // Cappuccino та Americano створіть за тим самим принципом,
// з власним додатковим полем (foamLevel і waterVolumeMl відповідно)

}
