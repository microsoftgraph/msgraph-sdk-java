package com.microsoft.graph.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PrinterShare extends PrinterBase implements Parsable {
    /**
     * Instantiates a new {@link PrinterShare} and sets the default values.
     */
    public PrinterShare() {
        super();
        this.setOdataType("#microsoft.graph.printerShare");
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PrinterShare}
     */
    @jakarta.annotation.Nonnull
    public static PrinterShare createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PrinterShare();
    }
    /**
     * Gets the allowAllUsers property value. If true, all users and groups will be granted access to this printer share. This supersedes the allow lists defined by the allowedUsers and allowedGroups navigation properties.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAllowAllUsers() {
        return this.backingStore.get("allowAllUsers");
    }
    /**
     * Gets the allowedGroups property value. The groups whose users have access to print using the printer.
     * @return a {@link java.util.List<Group>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Group> getAllowedGroups() {
        return this.backingStore.get("allowedGroups");
    }
    /**
     * Gets the allowedUsers property value. The users who have access to print using the printer.
     * @return a {@link java.util.List<User>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<User> getAllowedUsers() {
        return this.backingStore.get("allowedUsers");
    }
    /**
     * Gets the createdDateTime property value. The DateTimeOffset when the printer share was created. Read-only.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedDateTime() {
        return this.backingStore.get("createdDateTime");
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("allowAllUsers", (n) -> { this.setAllowAllUsers(n.getBooleanValue()); });
        deserializerMap.put("allowedGroups", (n) -> { this.setAllowedGroups(n.getCollectionOfObjectValues(Group::createFromDiscriminatorValue)); });
        deserializerMap.put("allowedUsers", (n) -> { this.setAllowedUsers(n.getCollectionOfObjectValues(User::createFromDiscriminatorValue)); });
        deserializerMap.put("createdDateTime", (n) -> { this.setCreatedDateTime(n.getOffsetDateTimeValue()); });
        deserializerMap.put("holdJobsForSecureRelease", (n) -> { this.setHoldJobsForSecureRelease(n.getBooleanValue()); });
        deserializerMap.put("printer", (n) -> { this.setPrinter(n.getObjectValue(Printer::createFromDiscriminatorValue)); });
        deserializerMap.put("pullPrintPrinter", (n) -> { this.setPullPrintPrinter(n.getObjectValue(PullPrintPrinter::createFromDiscriminatorValue)); });
        deserializerMap.put("viewPoint", (n) -> { this.setViewPoint(n.getObjectValue(PrinterShareViewpoint::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the holdJobsForSecureRelease property value. Indicates whether print jobs that are sent to this printer share are held in the cloud until a user releases them at the printer.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHoldJobsForSecureRelease() {
        return this.backingStore.get("holdJobsForSecureRelease");
    }
    /**
     * Gets the printer property value. The printer associated with this printer share.
     * @return a {@link Printer}
     */
    @jakarta.annotation.Nullable
    public Printer getPrinter() {
        return this.backingStore.get("printer");
    }
    /**
     * Gets the pullPrintPrinter property value. The pull print printer that is associated with this printer share.
     * @return a {@link PullPrintPrinter}
     */
    @jakarta.annotation.Nullable
    public PullPrintPrinter getPullPrintPrinter() {
        return this.backingStore.get("pullPrintPrinter");
    }
    /**
     * Gets the viewPoint property value. Additional data for a printer share as viewed by the signed-in user.
     * @return a {@link PrinterShareViewpoint}
     */
    @jakarta.annotation.Nullable
    public PrinterShareViewpoint getViewPoint() {
        return this.backingStore.get("viewPoint");
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeBooleanValue("allowAllUsers", this.getAllowAllUsers());
        writer.writeCollectionOfObjectValues("allowedGroups", this.getAllowedGroups());
        writer.writeCollectionOfObjectValues("allowedUsers", this.getAllowedUsers());
        writer.writeOffsetDateTimeValue("createdDateTime", this.getCreatedDateTime());
        writer.writeBooleanValue("holdJobsForSecureRelease", this.getHoldJobsForSecureRelease());
        writer.writeObjectValue("printer", this.getPrinter());
        writer.writeObjectValue("pullPrintPrinter", this.getPullPrintPrinter());
        writer.writeObjectValue("viewPoint", this.getViewPoint());
    }
    /**
     * Sets the allowAllUsers property value. If true, all users and groups will be granted access to this printer share. This supersedes the allow lists defined by the allowedUsers and allowedGroups navigation properties.
     * @param value Value to set for the allowAllUsers property.
     */
    public void setAllowAllUsers(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("allowAllUsers", value);
    }
    /**
     * Sets the allowedGroups property value. The groups whose users have access to print using the printer.
     * @param value Value to set for the allowedGroups property.
     */
    public void setAllowedGroups(@jakarta.annotation.Nullable final java.util.List<Group> value) {
        this.backingStore.set("allowedGroups", value);
    }
    /**
     * Sets the allowedUsers property value. The users who have access to print using the printer.
     * @param value Value to set for the allowedUsers property.
     */
    public void setAllowedUsers(@jakarta.annotation.Nullable final java.util.List<User> value) {
        this.backingStore.set("allowedUsers", value);
    }
    /**
     * Sets the createdDateTime property value. The DateTimeOffset when the printer share was created. Read-only.
     * @param value Value to set for the createdDateTime property.
     */
    public void setCreatedDateTime(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.backingStore.set("createdDateTime", value);
    }
    /**
     * Sets the holdJobsForSecureRelease property value. Indicates whether print jobs that are sent to this printer share are held in the cloud until a user releases them at the printer.
     * @param value Value to set for the holdJobsForSecureRelease property.
     */
    public void setHoldJobsForSecureRelease(@jakarta.annotation.Nullable final Boolean value) {
        this.backingStore.set("holdJobsForSecureRelease", value);
    }
    /**
     * Sets the printer property value. The printer associated with this printer share.
     * @param value Value to set for the printer property.
     */
    public void setPrinter(@jakarta.annotation.Nullable final Printer value) {
        this.backingStore.set("printer", value);
    }
    /**
     * Sets the pullPrintPrinter property value. The pull print printer that is associated with this printer share.
     * @param value Value to set for the pullPrintPrinter property.
     */
    public void setPullPrintPrinter(@jakarta.annotation.Nullable final PullPrintPrinter value) {
        this.backingStore.set("pullPrintPrinter", value);
    }
    /**
     * Sets the viewPoint property value. Additional data for a printer share as viewed by the signed-in user.
     * @param value Value to set for the viewPoint property.
     */
    public void setViewPoint(@jakarta.annotation.Nullable final PrinterShareViewpoint value) {
        this.backingStore.set("viewPoint", value);
    }
}
