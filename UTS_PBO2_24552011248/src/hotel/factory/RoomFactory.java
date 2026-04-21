package hotel.factory;

import hotel.model.*;

public class RoomFactory {

    public static Room createRoom(String jenis) {
        switch (jenis) {
            case "1": return new StandardRoom();
            case "2": return new DeluxeRoom();
            case "3": return new SuiteRoom();
            default: return null;
        }
    }
}