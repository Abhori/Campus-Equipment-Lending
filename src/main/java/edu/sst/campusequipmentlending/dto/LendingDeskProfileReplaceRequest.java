package edu.sst.campusequipmentlending.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.Set;

public class LendingDeskProfileReplaceRequest {
    @NotBlank
    private String deskName;
    @NotBlank
    private String contactEmail;
    @NotBlank
    private String equipmentSummary;
    private Set<String> supportedCategories;

    public String getDeskName() { return deskName; }
    public void setDeskName(String deskName) { this.deskName = deskName; }
    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }
    public String getEquipmentSummary() { return equipmentSummary; }
    public void setEquipmentSummary(String equipmentSummary) { this.equipmentSummary = equipmentSummary; }
    public Set<String> getSupportedCategories() { return supportedCategories; }
    public void setSupportedCategories(Set<String> supportedCategories) { this.supportedCategories = supportedCategories; }
}
