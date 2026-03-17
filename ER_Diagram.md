# Database Entity-Relationship Diagram

This diagram represents the relationships between the `UserMaster`, `MasterFields`, and `UserSession` entities in the Spring Boot backend.

```mermaid
erDiagram
    USER_MASTER ||--o{ USER_SESSION : "has many"
    MASTER_FIELDS ||--o{ USER_SESSION : "associated with many"

    USER_MASTER {
        String userId PK "length=50"
        String username "UK, length=50, not null"
        String password "length=255, not null"
        Long mobileNumber "mapped to m_number"
    }

    MASTER_FIELDS {
        String mid PK "length=100"
        String macAddress "length=17"
        String os "length=50"
        LocalDate installationDate "mapped to installation_date"
    }

    USER_SESSION {
        Long id PK "Auto-generated"
        String userId FK "ManyToOne UserMaster"
        String mid FK "ManyToOne MasterFields"
        String otp "length=6"
        ZonedDateTime createdAt "mapped to created_at"
    }
```
