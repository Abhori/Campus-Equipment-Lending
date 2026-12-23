# Campus Equipment Lending

Spring Boot + JPA implementation of Lab 02.

## Setup

Requirements: JDK 17+ and Maven 3.9+.

```powershell
mvn spring-boot:run
```

The default database is persistent file-based H2 under `data/campus-equipment-lending`. It uses `ddl-auto: update`, so records survive application restarts. Configuration is in `src/main/resources/application.yml`.

## API

All write reads return DTOs. Create endpoints return 201; reads and updates return 200.

Profiles:
- `POST /api/profiles`
- `GET /api/profiles`
- `GET /api/profiles/{id}`
- `PUT /api/profiles/{id}`
- `PATCH /api/profiles/{id}`
- `GET /api/profiles/search?tag=media`

Listings:
- `POST /api/listings`
- `GET /api/listings`
- `GET /api/listings/{id}`
- `PUT /api/listings/{id}`
- `PATCH /api/listings/{id}`
- `GET /api/listings/search?tag=camera`
- `GET /api/listings/by-owner/{ownerId}`

## Example DTOs

Profile create:

```json
{
  "deskName": "Media Lab Lending Desk",
  "contactEmail": "media-desk@example.test",
  "equipmentSummary": "Camera and audio equipment",
  "supportedCategories": ["media"]
}
```

Listing create:

```json
{
  "assetName": "Camera CAM-014",
  "description": "Mirrorless camera kit with battery and bag",
  "equipmentCategories": ["camera"],
  "ownerId": 1
}
```

PUT is a full editable-state replacement. PATCH changes only supplied fields. Explicit JSON `null` is treated as not supplied/ignored for patch fields; omitted fields are preserved. For example, patching `{"deskName":"Main Media Desk"}` preserves email, summary, and categories.

## Verification checklist

- Create a profile and listing; verify DTO responses and 201 status.
- GET list/search/find and verify 200 and empty arrays for no matches.
- Mixed-case tag searches (for example `MEDIA` and `CaMeRa`) match complete tags.
- PUT replaces full editable state.
- PATCH one field and verify the remaining fields are preserved.
- Restart the application and verify records remain.
- Unknown IDs and unknown owners return 404.
- Duplicate or conflicting case-insensitive profile email returns 409.
- Missing/blank required values return 400.
- GET owner listings for an existing owner and unknown owner (404).
