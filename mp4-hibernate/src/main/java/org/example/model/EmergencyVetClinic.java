package org.example.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Transient;

@Entity
public class EmergencyVetClinic extends VetClinic {

    private int emergencyRoomCount;

    private boolean support24_7;

    public EmergencyVetClinic() {
    }

    public EmergencyVetClinic(
            String name,
            String address,
            int emergencyRoomCount,
            boolean support24_7
    ) {

        super(name, address);

        setEmergencyRoomCount(emergencyRoomCount);

        this.support24_7 = support24_7;
    }

    public int getEmergencyRoomCount() {
        return emergencyRoomCount;
    }

    public void setEmergencyRoomCount(int emergencyRoomCount) {

        if (emergencyRoomCount < 0) {
            throw new IllegalArgumentException(
                    "Emergency room count cannot be negative"
            );
        }

        this.emergencyRoomCount = emergencyRoomCount;
    }

    public boolean isSupport24_7() {
        return support24_7;
    }

    public void setSupport24_7(boolean support24_7) {
        this.support24_7 = support24_7;
    }

    @Override
    @Transient
    public String getClinicType() {
        return "Emergency clinic";
    }

    @Override
    public String toString() {
        return "EmergencyVetClinic{" +
                "id=" + getId() +
                ", clinicType='" + getClinicType() + '\'' +
                ", emergencyRoomCount=" + emergencyRoomCount +
                ", support24_7=" + support24_7 +
                '}';
    }
}