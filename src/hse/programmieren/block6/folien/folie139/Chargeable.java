package hse.programmieren.block6.folien.folie139;

// region folie
public interface Chargeable {

    void charge(int kWh);

    void startCharging();

    void stopCharging();

    boolean isCharging();

    int getBatteryLevel();

    int getRemainingChargeTime();
// endregion
}
