package edu.sst.campusequipmentlending.service;

import edu.sst.campusequipmentlending.dto.LendingDeskProfileCreateRequest;
import edu.sst.campusequipmentlending.dto.LendingDeskProfilePatchRequest;
import edu.sst.campusequipmentlending.dto.LendingDeskProfileReplaceRequest;
import edu.sst.campusequipmentlending.dto.LendingDeskProfileResponse;
import edu.sst.campusequipmentlending.entity.LendingDeskProfile;
import edu.sst.campusequipmentlending.repository.LendingDeskProfileRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.LinkedHashSet;
import java.util.List;

@Service
@Transactional
public class LendingDeskProfileService {
    private final LendingDeskProfileRepository repository;

    public LendingDeskProfileService(LendingDeskProfileRepository repository) {
        this.repository = repository;
    }

    public LendingDeskProfileResponse create(LendingDeskProfileCreateRequest request) {
        ensureEmailAvailable(request.getContactEmail(), null);
        LendingDeskProfile entity = new LendingDeskProfile();
        applyEditable(entity, request.getDeskName(), request.getContactEmail(), request.getEquipmentSummary(), request.getSupportedCategories());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public List<LendingDeskProfileResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public LendingDeskProfileResponse findById(Long id) {
        return toResponse(findEntity(id));
    }

    public LendingDeskProfileResponse replace(Long id, LendingDeskProfileReplaceRequest request) {
        LendingDeskProfile entity = findEntity(id);
        ensureEmailAvailable(request.getContactEmail(), id);
        applyEditable(entity, request.getDeskName(), request.getContactEmail(), request.getEquipmentSummary(), request.getSupportedCategories());
        return toResponse(repository.save(entity));
    }

    public LendingDeskProfileResponse patch(Long id, LendingDeskProfilePatchRequest request) {
        LendingDeskProfile entity = findEntity(id);
        if (request.isDeskNameSet() && request.getDeskName() != null) {
            requireText(request.getDeskName(), "deskName");
            entity.setDeskName(request.getDeskName());
        }
        if (request.isContactEmailSet() && request.getContactEmail() != null) {
            requireText(request.getContactEmail(), "contactEmail");
            ensureEmailAvailable(request.getContactEmail(), id);
            entity.setContactEmail(request.getContactEmail());
        }
        if (request.isEquipmentSummarySet() && request.getEquipmentSummary() != null) {
            requireText(request.getEquipmentSummary(), "equipmentSummary");
            entity.setEquipmentSummary(request.getEquipmentSummary());
        }
        if (request.isSupportedCategoriesSet() && request.getSupportedCategories() != null) {
            entity.setSupportedCategories(normalize(request.getSupportedCategories()));
        }
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public List<LendingDeskProfileResponse> searchByTag(String tag) {
        requireText(tag, "tag");
        return repository.findDistinctByTag(tag).stream().map(this::toResponse).toList();
    }

    private LendingDeskProfile findEntity(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Lending desk profile not found"));
    }

    private void ensureEmailAvailable(String email, Long currentId) {
        requireText(email, "contactEmail");
        repository.findByEmailIgnoreCase(email).ifPresent(existing -> {
            if (!existing.getId().equals(currentId)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Contact email already exists");
            }
        });
    }

    private void applyEditable(LendingDeskProfile entity, String deskName, String email, String summary, java.util.Set<String> categories) {
        requireText(deskName, "deskName");
        requireText(email, "contactEmail");
        requireText(summary, "equipmentSummary");
        entity.setDeskName(deskName);
        entity.setContactEmail(email);
        entity.setEquipmentSummary(summary);
        entity.setSupportedCategories(normalize(categories));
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

    private LendingDeskProfileResponse toResponse(LendingDeskProfile entity) {
        LendingDeskProfileResponse response = new LendingDeskProfileResponse();
        response.setId(entity.getId());
        response.setDeskName(entity.getDeskName());
        response.setContactEmail(entity.getContactEmail());
        response.setEquipmentSummary(entity.getEquipmentSummary());
        response.setSupportedCategories(new LinkedHashSet<>(entity.getSupportedCategories()));
        return response;
    }
}
