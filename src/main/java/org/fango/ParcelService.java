package org.fango;

public class ParcelService {
    public static double calculateCost(Parcel parcel) {
        double cost;

        switch (parcel.zone) {
            case 1: // Local
               cost = parcel.weight * App.LocalCost;
                break;

            case 2: // National
                cost = parcel.weight * App.NationalCost;
                break;

            case 3: // International
                cost = parcel.weight * App.InternationalCost;
                break;

            default:
                System.out.println("Invalid delivery zone!");
                return 0;
        }

        return cost;
    }

}
