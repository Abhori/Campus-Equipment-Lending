package edu.sst.campusequipmentlending.service;

import edu.sst.campusequipmentlending.dto.EquipmentItemCreateRequest;
import edu.sst.campusequipmentlending.dto.EquipmentItemPatchRequest;
import edu.sst.campusequipmentlending.dto.EquipmentItemReplaceRequest;
import edu.sst.campusequipmentlending.dto.EquipmentItemResponse;
import edu.sst.campusequipmentlending.entity.EquipmentItem;
import edu.sst.campusequipmentlending.entity.LendingDeskProfile;
import edu.sst.campusequipmentlending.repository.EquipmentItemRepository;
import edu.sst.campusequipmentlending.repository.LendingDeskProfileRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.LinkedHashSet;
import java.util.List;

@Service
@Transactional
public class EquipmentItemService {
    private final EquipmentItemRepository repository;
    private final LendingDeskProfileRepository profileRepository;

    public EquipmentItemService(EquipmentItemRepository repository, LendingDeskProfileRepository profileRepository) {
        this.repository = repository;
        this.profileRepository = profileRepository;
    }

    public EquipmentItemResponse create(EquipmentItemCreateRequest request) {
        LendingDeskProfile owner = findOwner(request.getOwnerId());
        EquipmentItem entity = new EquipmentItem();
        applyEditable(entity, request.getAssetName(), request.getDescription(), request.getEquipmentCategories(), owner);
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public List<EquipmentItemResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public EquipmentItemResponse findById(Long id) {
        return toResponse(findEntity(id));
    }

    public EquipmentItemResponse replace(Long id, EquipmentItemReplaceRequest request) {
        EquipmentItem entity = findEntity(id);
        LendingDeskProfile owner = findOwner(request.getOwnerId());
        applyEditable(entity, request.getAssetName(), request.getDescription(), request.getEquipmentCategories(), owner);
        return toResponse(repository.save(entity));
    }

    public EquipmentItemResponse patch(Long id, EquipmentItemPatchRequest request) {
        EquipmentItem entity = findEntity(id);
        if (request.isAssetNameSet() && request.getAssetName() != null) {
            requireText(request.getAssetName(), "assetName");
            entity.setAssetName(request.getAssetName());
        }
        if (request.isDescriptionSet() && request.getDescription() != null) {
            requireText(request.getDescription(), "description");
            entity.setDescription(request.getDescription());
        }
        if (request.isEquipmentCategoriesSet() && request.getEquipmentCategories() != null) {
            entity.setEquipmentCategories(normalize(request.getEquipmentCategories()));
        }
        if (request.isOwnerIdSet() && request.getOwnerId() != null) {
            entity.setOwner(findOwner(request.getOwnerId()));
        }
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public List<EquipmentItemResponse> searchByTag(String tag) {
        requireText(tag, "tag");
        return repository.findDistinctByTag(tag).stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<EquipmentItemResponse> findByOwnerId(Long ownerId) {
        findOwner(ownerId);
        return repository.findByOwner_Id(ownerId).stream().map(this::toResponse).toList();
    }

    private EquipmentItem findEntity(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipment item not found"));
    }

    private LendingDeskProfile findOwner(Long ownerId) {
        if (ownerId == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ownerId is required");
        return profileRepository.findById(ownerId).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Owning lending desk profile not found"));
    }

    private void applyEditable(EquipmentItem entity, String assetName, String description,
                               java.util.Set<String> categories, LendingDeskProfile owner) {
        requireText(assetName, "assetName");
        requireText(description, "description");
        entity.setAssetName(assetName);
        entity.setDescription(description);
        entity.setEquipmentCategories(normalize(categories));
        entity.setOwner(owner);
    }

    private LinkedHashSet<String> normalize(java.util.Set<String> values) {
        if (values == null) return new LinkedHashSet<>();
        LinkedHashSet<String> normalized = new LinkedHashSet<>();
        for (String value : values) {
            if (value != null && !value.isBlank()) normalized.add(value);
        }
        return normalized;
    }

    private void requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, field + " is required");
        }
    }

    private EquipmentItemResponse toResponse(EquipmentItem entity) {
        EquipmentItemResponse response = new EquipmentItemResponse();
        response.setId(entity.getId());
        response.setAssetName(entity.getAssetName());
        response.setDescription(entity.getDescription());
        response.setEquipmentCategories(new LinkedHashSet<>(entity.getEquipmentCategories()));
        response.setOwnerId(entity.getOwner().getId());
        return response;
    }
}
