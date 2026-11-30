package com.microsoft.graph.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PrintJobReleaseMethods implements ValuedEnum {
    None("none"),
    Unknown("unknown"),
    Badge("badge"),
    Biometrics("biometrics"),
    UsernamePassword("usernamePassword"),
    UnknownFutureValue("unknownFutureValue");
    public final String value;
    PrintJobReleaseMethods(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PrintJobReleaseMethods forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "none": return None;
            case "unknown": return Unknown;
            case "badge": return Badge;
            case "biometrics": return Biometrics;
            case "usernamePassword": return UsernamePassword;
            case "unknownFutureValue": return UnknownFutureValue;
            default: return null;
        }
    }
}
