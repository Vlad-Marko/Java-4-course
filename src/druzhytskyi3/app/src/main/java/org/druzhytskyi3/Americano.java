package druzhytskyi3.app.src.main.java.org.druzhytskyi3;

import org.druzhytskyi3.CoffeeDrink;

public class Americano extends CoffeeDrink {

    private int waterVolumeMl;


    public Americano(String name, int volumeMl, double price, int temperatureC, int waterVolumeMl) {
        super(name, volumeMl, price, temperatureC);
        setWaterVolumeMl(waterVolumeMl);
    }
    public int getWaterVolumeMl() {
        return waterVolumeMl;

    }

    public void setWaterVolumeMl(int waterVolumeMl) {
        if (waterVolumeMl >= 0){
            this.waterVolumeMl = waterVolumeMl;
        }
    }


    @Override
    public String getDescription(){

        return super.getDescription() + "\nОб'єм води: " + getWaterVolumeMl() + "мл";
    }
}
