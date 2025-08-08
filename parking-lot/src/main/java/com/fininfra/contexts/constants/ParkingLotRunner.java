package com.fininfra.contexts.constants;

import com.fininfra.contexts.PaymentsConstant;
import com.fininfra.contexts.impl.Location;
import com.fininfra.contexts.impl.ParkingFloor;
import com.fininfra.contexts.impl.ParkingLot;
import com.fininfra.contexts.impl.Ticket;
import com.fininfra.contexts.impl.factory.PaymentFactory;
import com.fininfra.contexts.impl.factory.PricingFactory;
import com.fininfra.contexts.impl.gates.EntranceGate;
import com.fininfra.contexts.impl.gates.ExitGate;
import com.fininfra.contexts.impl.parkingSpot.FourWheelerSpot;
import com.fininfra.contexts.impl.parkingSpot.HeavyVehiclesSpot;
import com.fininfra.contexts.impl.parkingSpot.TwoWheelerSpot;
import com.fininfra.contexts.impl.vehicles.FourWheeler;
import com.fininfra.contexts.intf.Vehicle;

public class ParkingLotRunner {
   public static void run(){
      ParkingLot.init();
      ParkingLot parkingLot= ParkingLot.getInstance();

      ParkingFloor floor= new ParkingFloor(1);
      floor.addAvailableSpots(new TwoWheelerSpot(1,1, new Location(1, 1)));
      floor.addAvailableSpots(new TwoWheelerSpot(1,2, new Location(1, 3)));
      floor.addAvailableSpots(new FourWheelerSpot(1,3, new Location(1, 5)));
      floor.addAvailableSpots(new FourWheelerSpot(1,4, new Location(1, 9)));
      floor.addAvailableSpots(new HeavyVehiclesSpot(1,5,new Location(2,1)));
      floor.addAvailableSpots(new HeavyVehiclesSpot(1,6,new Location(2,5)));

      parkingLot.addParkingFloor(floor);

      parkingLot.addEntranceGate(new EntranceGate(1, new Location(0, 0)));
      parkingLot.addEntranceGate(new EntranceGate(2, new Location(10, 0)));

      parkingLot.addExitGate(new ExitGate(1, new Location(10, 0)));
      parkingLot.addExitGate(new ExitGate(2, new Location(10, 10)));

      EntranceGate entranceGate1 = parkingLot.getEntranceGateById(1);

      Vehicle car = new FourWheeler("SFGSF3F");
      Ticket carTicket = entranceGate1.parkVehicle(car, PricingFactory.getPriceStrategy(PriceStrategyConstant.DAILY));

      Vehicle jeep = new FourWheeler("5FHDF5");
      Ticket jeepTicket = entranceGate1.parkVehicle(jeep, PricingFactory.getPriceStrategy(PriceStrategyConstant.HOURLY));

      Vehicle car2 = new FourWheeler("AGWTGER5");
      Ticket car2Ticket = entranceGate1.parkVehicle(car2, PricingFactory.getPriceStrategy(PriceStrategyConstant.DAILY));

      ExitGate exitGate = parkingLot.getExitGateById(1);
      exitGate.vehicleExit(carTicket, PaymentFactory.getPaymentStrategy(PaymentsConstant.PAYTM));

      car2Ticket = entranceGate1.parkVehicle(car2, PricingFactory.getPriceStrategy(PriceStrategyConstant.DAILY));


   }
}
