package edu.sst.campusequipmentlending.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

public class EquipmentItemReplaceRequest {
    @NotBlank
    private String assetName;
    @NotBlank
    private String description;
    private Set<String> equipmentCategories;
    @NotNull
    private Long ownerId;

    public String getAssetName() { return assetName; }
    public void setAssetName(String assetName) { this.assetName = assetName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Set<String> getEquipmentCategories() { return equipmentCategories; }
    public void setEquipmentCategories(Set<String> equipmentCategories) { this.equipmentCategories = equipmentCategories; }
    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
}
