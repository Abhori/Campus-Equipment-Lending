package edu.sst.campusequipmentlending.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "lending_desk_profiles")
public class LendingDeskProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String deskName;

    @Column(nullable = false, unique = true)
    private String contactEmail;

    @Column(nullable = false)
    private String equipmentSummary;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "profile_supported_categories", joinColumns = @JoinColumn(name = "profile_id"))
    @Column(name = "category")
    private Set<String> supportedCategories = new LinkedHashSet<>();

    @OneToMany(mappedBy = "owner")
    private List<EquipmentItem> equipmentItems = new ArrayList<>();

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
    public List<EquipmentItem> getEquipmentItems() { return equipmentItems; }
    public void setEquipmentItems(List<EquipmentItem> equipmentItems) { this.equipmentItems = equipmentItems; }
}
