# vetcare
A veterinary health platform for pet owners and clients


## Backend

Requires JDK 17. Maven is provided through the Maven Wrapper.

Run tests on Windows:

```powershell
cd backend
.\mvnw.cmd test
```

Build the JAR:

```powershell
.\mvnw.cmd clean package
```

Generated files are stored in `backend/target/`.