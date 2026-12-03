package com.microsoft.graph.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PullPrintPrinterCreateOperation extends PrintOperation implements Parsable {
    /**
     * Instantiates a new {@link PullPrintPrinterCreateOperation} and sets the default values.
     */
    public PullPrintPrinterCreateOperation() {
        super();
        this.setOdataType("#microsoft.graph.pullPrintPrinterCreateOperation");
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PullPrintPrinterCreateOperation}
     */
    @jakarta.annotation.Nonnull
    public static PullPrintPrinterCreateOperation createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PullPrintPrinterCreateOperation();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("pullPrintPrinter", (n) -> { this.setPullPrintPrinter(n.getObjectValue(PullPrintPrinter::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the pullPrintPrinter property value. The pull print printer that this operation creates.
     * @return a {@link PullPrintPrinter}
     */
    @jakarta.annotation.Nullable
    public PullPrintPrinter getPullPrintPrinter() {
        return this.backingStore.get("pullPrintPrinter");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeObjectValue("pullPrintPrinter", this.getPullPrintPrinter());
    }
    /**
     * Sets the pullPrintPrinter property value. The pull print printer that this operation creates.
     * @param value Value to set for the pullPrintPrinter property.
     */
    public void setPullPrintPrinter(@jakarta.annotation.Nullable final PullPrintPrinter value) {
        this.backingStore.set("pullPrintPrinter", value);
    }
}
