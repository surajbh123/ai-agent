# User Mapping Solution: db-common to db-workflow-service

## Overview
This solution allows you to map User data from **db-common** (DTO/POJO) to **db-workflow-service** (JPA Entity) and automatically insert into the database.

## Architecture

### 1. db-common User (DTO)
- **Location**: `apps/db-common/src/main/java/com/example/dbcommon/User.java`
- **Purpose**: Data Transfer Object (DTO) - used for API communication
- **Features**: Simple POJO with Lombok `@Data` annotation

### 2. db-workflow-service User (Entity)
- **Location**: `apps/db-workflow-service/src/main/java/com/db/workflow/service/Entity/User.java`
- **Purpose**: JPA Entity - mapped to database table `USERS`
- **Features**: 
  - JPA annotations (`@Entity`, `@Table`, `@Column`)
  - Lombok `@Data` for getters/setters
  - Maps to database table with specific column names

### 3. UserMapper
- **Location**: `apps/db-workflow-service/src/main/java/com/db/workflow/service/mapper/UserMapper.java`
- **Purpose**: Converts between db-common User and db-workflow-service User
- **Key Feature**: Uses Spring's `BeanUtils.copyProperties()` for **automatic field mapping**

## How It Works

### Automatic Field Mapping
The `UserMapper` uses reflection-based field copying:

```java
BeanUtils.copyProperties(source, target);
```

**This means:**
- ✅ Any field with the **same name** in both classes will be automatically copied
- ✅ When you add a new field to **both** User classes, the mapper will automatically handle it
- ✅ No code changes needed in the mapper when adding matching fields

### Usage Example

```java
@Service
public class UserService {
    
    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private UserRepository userRepository;
    
    public User saveUser(com.example.dbcommon.User commonUser) {
        // Convert DTO to Entity
        User entity = userMapper.toEntity(commonUser);
        
        // Save to database
        return userRepository.save(entity);
    }
}
```

## Adding New Fields

### Step 1: Add field to db-common User
```java
// apps/db-common/src/main/java/com/example/dbcommon/User.java
@Data
public class User {
    private String userId;
    private String firstName;
    // ... existing fields
    private String phoneNumber;  // NEW FIELD
}
```

### Step 2: Add field to db-workflow-service User
```java
// apps/db-workflow-service/src/main/java/com/db/workflow/service/Entity/User.java
@Data
@Entity
@Table(name = "USERS")
public class User {
    @Id
    @Column(name = "USER_ID")
    private String userId;
    
    // ... existing fields
    
    @Column(name = "PHONE_NUMBER")  // NEW FIELD
    private String phoneNumber;
}
```

### Step 3: Done! ✅
The `UserMapper` will automatically map the `phoneNumber` field without any code changes because both fields have the same name.

## Important Notes

1. **Field Name Matching**: The field names must match exactly (case-sensitive)
   - ✅ `phoneNumber` in both classes will map
   - ❌ `phoneNumber` vs `phone_number` will NOT map automatically

2. **Database Column Names**: Can be different from field names
   - The entity uses `@Column(name = "PHONE_NUMBER")` for database
   - Java field name is `phoneNumber`
   - Mapper uses Java field names, not column names

3. **Data Types**: Field types should be compatible
   - ✅ String to String
   - ✅ Integer to Integer
   - ⚠️ String to Integer requires custom mapping

4. **Null Handling**: `BeanUtils.copyProperties()` copies null values by default

## Files Created/Modified

### Created:
1. `UserMapper.java` - Handles automatic DTO ↔ Entity conversion
2. `UserService.java` - Example service showing usage
3. `USER_MAPPING_README.md` - This documentation

### Modified:
- `User.java` (db-workflow-service) - Added `@Data` for Lombok support

## Dependencies Required

The db-workflow-service already has these dependencies in `build.gradle`:
```gradle
implementation 'com.example:db-common:0.0.1-demo'
implementation 'org.springframework.boot:spring-boot-starter-data-jpa'
compileOnly 'org.projectlombok:lombok'
```

## Alternative: MapStruct (Optional)
For more advanced mapping scenarios, you could use MapStruct instead of BeanUtils:

```java
@Mapper(componentModel = "spring")
public interface UserMapper {
    com.db.workflow.service.Entity.User toEntity(com.example.dbcommon.User dto);
    com.example.dbcommon.User toDTO(com.db.workflow.service.Entity.User entity);
}
```

Benefits:
- Compile-time code generation
- Better performance
- Explicit mapping configuration
- Type-safe

To use MapStruct, add to `build.gradle`:
```gradle
implementation 'org.mapstruct:mapstruct:1.5.5.Final'
annotationProcessor 'org.mapstruct:mapstruct-processor:1.5.5.Final'
```
