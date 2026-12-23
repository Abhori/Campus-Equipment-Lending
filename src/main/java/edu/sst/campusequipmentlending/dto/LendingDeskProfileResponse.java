package edu.sst.campusequipmentlending.dto;

import java.util.Set;

public class LendingDeskProfileResponse {
    private Long id;
    private String deskName;
    private String contactEmail;
    private String equipmentSummary;
    private Set<String> supportedCategories;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDeskName() { return deskName; }
    public void setDeskName(String deskName) { this.deskName = deskName; }
    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }
    public String getEquipmentSummary() { return equipmentSummary; }
    public void setEquipmentSummary(String equipmentSummary) { this.equipmentSummary = equipmentSummary; }
    public Set<String> getSupportedCategories() { return supportedCategories; }
    public void setSupportedCategories(Set<String> supportedCategories) { this.supportedCategories = supportedCategories; }
}
