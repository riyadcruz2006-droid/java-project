package com.javaproject.model;

import java.io.Serializable;
import java.util.Objects;

public class InteractionId implements Serializable {

    private String medicine1;
    private String medicine2;

    public InteractionId() {
    }

    public InteractionId(String medicine1, String medicine2) {
        this.medicine1 = medicine1;
        this.medicine2 = medicine2;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InteractionId that)) {
            return false;
        }
        return Objects.equals(medicine1, that.medicine1)
            && Objects.equals(medicine2, that.medicine2);
    }

    @Override
    public int hashCode() {
        return Objects.hash(medicine1, medicine2);
    }
}
