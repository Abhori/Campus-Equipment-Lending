package edu.sst.campusequipmentlending.dto;

import com.fasterxml.jackson.annotation.JsonSetter;

import java.util.Set;

public class EquipmentItemPatchRequest {
    private String assetName;
    private String description;
    private Set<String> equipmentCategories;
    private Long ownerId;
    private boolean assetNameSet;
    private boolean descriptionSet;
    private boolean equipmentCategoriesSet;
    private boolean ownerIdSet;

    public String getAssetName() { return assetName; }
    @JsonSetter("assetName")
    public void setAssetName(String assetName) { this.assetName = assetName; assetNameSet = true; }
    public String getDescription() { return description; }
    @JsonSetter("description")
    public void setDescription(String description) { this.description = description; descriptionSet = true; }
    public Set<String> getEquipmentCategories() { return equipmentCategories; }
    @JsonSetter("equipmentCategories")
    public void setEquipmentCategories(Set<String> equipmentCategories) { this.equipmentCategories = equipmentCategories; equipmentCategoriesSet = true; }
    public Long getOwnerId() { return ownerId; }
    @JsonSetter("ownerId")
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; ownerIdSet = true; }
    public boolean isAssetNameSet() { return assetNameSet; }
    public boolean isDescriptionSet() { return descriptionSet; }
    public boolean isEquipmentCategoriesSet() { return equipmentCategoriesSet; }
    public boolean isOwnerIdSet() { return ownerIdSet; }
}
