package Basicsjava.InnerClasses.StaticNested;

public class VehicleType {

    interface Vehicle{

        public int getNoOfWheels();
    }

    class Bus implements Vehicle{

        @Override
        public int getNoOfWheels() {
            return 6;
        }
    }

    class Auto implements Vehicle{

        @Override
        public int getNoOfWheels() {
            return 3;
        }
    }
}
