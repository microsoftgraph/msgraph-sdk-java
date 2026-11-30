package com.microsoft.graph.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PullPrintPrinter extends PrinterBase implements Parsable {
    /**
     * Instantiates a new {@link PullPrintPrinter} and sets the default values.
     */
    public PullPrintPrinter() {
        super();
        this.setOdataType("#microsoft.graph.pullPrintPrinter");
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PullPrintPrinter}
     */
    @jakarta.annotation.Nonnull
    public static PullPrintPrinter createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PullPrintPrinter();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("includeAllPrinters", (n) -> { this.setIncludeAllPrinters(n.getBooleanValue()); });
        deserializerMap.put("printers", (n) -> { this.setPrinters(n.getCollectionOfObjectValues(Printer::createFromDiscriminatorValue)); });
        deserializerMap.put("registeredDateTime", (n) -> { this.setRegisteredDateTime(n.getOffsetDateTimeValue()); });
        deserializerMap.put("shares", (n) -> { this.setShares(n.getCollectionOfObjectValues(PrinterShare::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the includeAllPrinters property value. Indicates whether every printer in the tenant is automatically a member of this pull print printer. When true, the printers collection doesn&apos;t need to be managed explicitly.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIncludeAllPrinters() {
        return this.backingStore.get("includeAllPrinters");
    }
    /**
     * Gets the printers property value. The member printers at which print jobs sent to this pull print printer can be released. Use Add printer and Remove printer to manage explicit membership.
     * @return a {@link java.util.List<Printer>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Printer> getPrinters() {
        return this.backingStore.get("printers");
    }
    /**
     * Gets the registeredDateTime property value. The date and time when the pull print printer was registered. Read-only. The timestamp type represents date and time information using ISO 8601 format and is always in UTC. For example, midnight UTC on Jan 1, 2024, is 2024-01-01T00:00:00Z.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getRegisteredDateTime() {
        return this.backingStore.get("registeredDateTime");
    }
    /**
     * Gets the shares property value. The printer shares that are associated with this pull print printer.
     * @return a {@link java.util.List<PrinterShare>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PrinterShare> getShares() {
        return this.backingStore.get("shares");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeBooleanValue("includeAllPrinters", this.getIncludeAllPrinters());
        writer.writeCollectionOfObjectValues("printers", this.getPrinters());
        writer.writeOffsetDateTimeValue("registeredDateTime", this.getRegisteredDateTime());
        writer.writeCollectionOfObjectValues("shares", this.getShares());
    }
    /**
     * Sets the includeAllPrinters property value. Indicates whether every printer in the tenant is automatically a member of this pull print printer. When true, the printers collection doesn&apos;t need to be managed explicitly.
     * @param value Value to set for the includeAllPrinters property.
     */
    public void setIncludeAllPrinters(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("includeAllPrinters", value);
    }
    /**
     * Sets the printers property value. The member printers at which print jobs sent to this pull print printer can be released. Use Add printer and Remove printer to manage explicit membership.
     * @param value Value to set for the printers property.
     */
    public void setPrinters(@jakarta.annotation.Nullable final java.util.List<Printer> value) {
        this.backingStore.set("printers", value);
    }
    /**
     * Sets the registeredDateTime property value. The date and time when the pull print printer was registered. Read-only. The timestamp type represents date and time information using ISO 8601 format and is always in UTC. For example, midnight UTC on Jan 1, 2024, is 2024-01-01T00:00:00Z.
     * @param value Value to set for the registeredDateTime property.
     */
    public void setRegisteredDateTime(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("registeredDateTime", value);
    }
    /**
     * Sets the shares property value. The printer shares that are associated with this pull print printer.
     * @param value Value to set for the shares property.
     */
    public void setShares(@jakarta.annotation.Nullable final java.util.List<PrinterShare> value) {
        this.backingStore.set("shares", value);
    }
}
