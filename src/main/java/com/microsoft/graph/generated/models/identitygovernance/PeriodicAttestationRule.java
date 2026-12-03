package com.microsoft.graph.models.identitygovernance;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PeriodicAttestationRule extends LifecyclePolicyRule implements Parsable {
    /**
     * Instantiates a new {@link PeriodicAttestationRule} and sets the default values.
     */
    public PeriodicAttestationRule() {
        super();
        this.setOdataType("#microsoft.graph.identityGovernance.periodicAttestationRule");
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PeriodicAttestationRule}
     */
    @jakarta.annotation.Nonnull
    public static PeriodicAttestationRule createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PeriodicAttestationRule();
    }
    /**
     * Gets the attestationIntervalInDays property value. The number of days within which an identity must be attested to remain compliant with the rule.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAttestationIntervalInDays() {
        return this.backingStore.get("attestationIntervalInDays");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("attestationIntervalInDays", (n) -> { this.setAttestationIntervalInDays(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeIntegerValue("attestationIntervalInDays", this.getAttestationIntervalInDays());
    }
    /**
     * Sets the attestationIntervalInDays property value. The number of days within which an identity must be attested to remain compliant with the rule.
     * @param value Value to set for the attestationIntervalInDays property.
     */
    public void setAttestationIntervalInDays(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("attestationIntervalInDays", value);
    }
}
