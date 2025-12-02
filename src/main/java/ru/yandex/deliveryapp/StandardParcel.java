package main.java.ru.yandex.deliveryapp;

//стандартная
public class StandardParcel extends Parcel {

    StandardParcel(String  description,
                   double  weight,
                   String  deliveryAddress,
                   int     sendDay
    ) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public double calculateDeliveryCost() {
        return STANDARD_PARCEL_PRICE * weight;
    }

}
