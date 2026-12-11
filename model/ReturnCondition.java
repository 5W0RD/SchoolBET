package model;

public enum ReturnCondition {
    GOOD, FAIR, DAMAGED, LOST;

    /** Equipment status that results from returning an item in this condition. */
    public EquipmentStatus toEquipmentStatus() {
        switch (this) {
            case DAMAGED: return EquipmentStatus.DAMAGED;
            case LOST:    return EquipmentStatus.LOST;
            default:      return EquipmentStatus.AVAILABLE;
        }
    }
}
