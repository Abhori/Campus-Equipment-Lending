package edu.sst.campusequipmentlending.dto;

import com.fasterxml.jackson.annotation.JsonSetter;

import java.util.Set;

public class LendingDeskProfilePatchRequest {
    private String deskName;
    private String contactEmail;
    private String equipmentSummary;
    private Set<String> supportedCategories;
    private boolean deskNameSet;
    private boolean contactEmailSet;
    private boolean equipmentSummarySet;
    private boolean supportedCategoriesSet;

    public String getDeskName() { return deskName; }
    @JsonSetter("deskName")
    public void setDeskName(String deskName) { this.deskName = deskName; deskNameSet = true; }
    public String getContactEmail() { return contactEmail; }
    @JsonSetter("contactEmail")
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; contactEmailSet = true; }
    public String getEquipmentSummary() { return equipmentSummary; }
    @JsonSetter("equipmentSummary")
    public void setEquipmentSummary(String equipmentSummary) { this.equipmentSummary = equipmentSummary; equipmentSummarySet = true; }
    public Set<String> getSupportedCategories() { return supportedCategories; }
    @JsonSetter("supportedCategories")
    public void setSupportedCategories(Set<String> supportedCategories) { this.supportedCategories = supportedCategories; supportedCategoriesSet = true; }
    public boolean isDeskNameSet() { return deskNameSet; }
    public boolean isContactEmailSet() { return contactEmailSet; }
    public boolean isEquipmentSummarySet() { return equipmentSummarySet; }
    public boolean isSupportedCategoriesSet() { return supportedCategoriesSet; }
}
