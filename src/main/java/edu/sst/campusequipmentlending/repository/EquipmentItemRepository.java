package edu.sst.campusequipmentlending.repository;

import edu.sst.campusequipmentlending.entity.EquipmentItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EquipmentItemRepository extends JpaRepository<EquipmentItem, Long> {
    @Query("select distinct i from EquipmentItem i join i.equipmentCategories c where lower(c) = lower(:tag)")
    List<EquipmentItem> findDistinctByTag(@Param("tag") String tag);

    @Query("select i from EquipmentItem i where i.owner.id = :ownerId")
    List<EquipmentItem> findByOwner_Id(@Param("ownerId") Long ownerId);
}
