package org.example;

class InvalidVehicleNumberException extends Exception {
  public InvalidVehicleNumberException(String message) {
    super(message);
  }
}

class InvalidMobileNumberException extends Exception {
  public InvalidMobileNumberException(String message) {
    super(message);
  }
}

class FullParkingLotException extends Exception {
  public FullParkingLotException(String message) {
    super(message);
  }
}

class InvalidExitException extends Exception {
  public InvalidExitException(String message) {
    super(message);
  }
}
