package org.druzhytskyi3;

public class CoffeeDrink {

    private String name;
    private int volumeMl;
    private double price;
    private int temperatureC;

    public CoffeeDrink(String name, int volumeMl, double price, int temperatureC) {
        setName(name);
        setPrice(price);
        setTemperatureC(temperatureC);
        setVolumeMl(volumeMl);
        // тут має бути ваш код (у т.ч. виклик сеттерів для валідації значень)
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getVolumeMl() {
        return volumeMl;
    }

    public void setVolumeMl(int volumeMl) {
        if(volumeMl >= 0){
            this.volumeMl = volumeMl;
        }

    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if(price >= 0){
            this.price = price;
        }

    }

    public int getTemperatureC() {
        return temperatureC;
    }

    public void setTemperatureC(int temperatureC) {
        if(temperatureC >= 0 && temperatureC <= 100)
            this.temperatureC = temperatureC;
    }


    // тут мають бути геттери та сеттери з валідацією

    public String getDescription() {
        // тут має бути ваш код: поверніть рядок з описом напою
        return "Назва: " + getName() + "\nКількість: " + getVolumeMl() + "мл \nТемпература: " + getTemperatureC() + "" +
                " С \nЦіна: " + getPrice() + "грн";
    }
}
