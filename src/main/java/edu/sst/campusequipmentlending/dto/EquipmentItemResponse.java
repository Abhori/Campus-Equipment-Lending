package edu.sst.campusequipmentlending.dto;

import java.util.Set;

public class EquipmentItemResponse {
    private Long id;
    private String assetName;
    private String description;
    private Set<String> equipmentCategories;
    private Long ownerId;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getAssetName() { return assetName; }
    public void setAssetName(String assetName) { this.assetName = assetName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Set<String> getEquipmentCategories() { return equipmentCategories; }
    public void setEquipmentCategories(Set<String> equipmentCategories) { this.equipmentCategories = equipmentCategories; }
    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
}
