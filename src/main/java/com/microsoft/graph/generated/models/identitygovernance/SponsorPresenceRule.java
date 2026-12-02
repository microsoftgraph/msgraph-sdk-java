package com.microsoft.graph.models.identitygovernance;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SponsorPresenceRule extends LifecyclePolicyRule implements Parsable {
    /**
     * Instantiates a new {@link SponsorPresenceRule} and sets the default values.
     */
    public SponsorPresenceRule() {
        super();
        this.setOdataType("#microsoft.graph.identityGovernance.sponsorPresenceRule");
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SponsorPresenceRule}
     */
    @jakarta.annotation.Nonnull
    public static SponsorPresenceRule createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SponsorPresenceRule();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("minimumSponsorCount", (n) -> { this.setMinimumSponsorCount(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the minimumSponsorCount property value. The minimum number of sponsors that an identity must have to remain compliant with the rule.
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMinimumSponsorCount() {
        return this.backingStore.get("minimumSponsorCount");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeIntegerValue("minimumSponsorCount", this.getMinimumSponsorCount());
    }
    /**
     * Sets the minimumSponsorCount property value. The minimum number of sponsors that an identity must have to remain compliant with the rule.
     * @param value Value to set for the minimumSponsorCount property.
     */
    public void setMinimumSponsorCount(@jakarta.annotation.Nullable final Integer value) {
        this.backingStore.set("minimumSponsorCount", value);
    }
}
