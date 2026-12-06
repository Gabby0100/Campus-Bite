# CampusBite (Spring Boot + React)

## Backend (copy into your existing Spring Boot project)
Copy the 5 files in `src/main/java/com/factor/campusbite/` into the same folder in IntelliJ.
Delete the old `Server.java`. Your `pom.xml` needs `spring-boot-starter-web`.
Run `CampusBiteApplication` -> API on http://localhost:8080

## Frontend
    cd frontend
    npm install
    npm run dev      # http://localhost:5173 (proxies /api to :8080)

## One-jar deploy (optional)
    npm run build
    copy everything in frontend/dist into src/main/resources/static/
Then Spring serves the React app itself at http://localhost:8080.
