# 🐾 Petstore API Automation Project  

This project demonstrates **REST API automation** using **RestAssured**, **TestNG**, and **Java**, following a structured workflow from API endpoints to test execution.  

## Key Highlights  

- **Chosen API:** Petstore API (User endpoints)  
- **Test Cases:** Prepared in Excel for data-driven testing  
- **Automation Workflow:** Implemented using **REST Assured**  

---

## ✅ Project Setup  

- **Maven Project in Eclipse**  
- **Dependencies in `pom.xml`:**  
  - RestAssured  
  - TestNG  
  - JSON & JsonPath  
  - JsonSchema Validator  
  - ScribeJava (OAuth authentication)  
  - JavaFaker (for fake data generation)  
  - AventStack (ExtentReports for reporting)  
  - ApachePOI & ApachePOI OOXML (Excel test data import)  

- **Project Structure:**  
  - `endpoints` → API routes  
  - `payload` → POJO classes  
  - `tests` → Test classes  
  - `utilities` → Helper classes  
  - `reports` & `logs` → Main folder  
  - Removed unnecessary `src/main/java` & `src/main/resources`  

---

## 🔗 API Routing  

- **Routes Class:**  
  - Store **base URL**, **POST**, **GET**, **PUT**, **DELETE** URLs  
  - Used in `UserEndpoints` for API calls  

- **UserEndpoints Class:**  
  - Methods for **Create**, **Read**, **Update**, **Delete** user  
  - Header setup, path parameters, request body, and response handling  
  - Returns response for validation  

---

## 📦 POJO Class  

- **User Class (payload package):**  
  - Maps variables from Petstore API response  
  - Includes getters & setters  
  - Integrated into `UserEndpoints` for API requests  

---

## 🧪 Test Implementation  

- **Test Class:**  
  - `@BeforeClass` → Setup & initialization  
  - Generate dynamic test data using **Faker**  
  - Pass data into **POJO object**  
  - API call test methods → call `UserEndpoints` methods  
  - Log responses & validate **status codes**  

---

## ⚙️ Running Tests  

- **Via Maven (`pom.xml`)**  
  - Plugins: `maven-surefire-plugin`, `maven-compiler-plugin`  
  - Configure `<suiteXmlFiles>` in `<build>` section  

- **Via Terminal (Mac):**  
  - Download Apache Maven tar file  
  - Add Maven to PATH  
  - Verify installation: `mvn -v`  
  - Execute tests: `mvn test`  

---

This project showcases **end-to-end API automation** with **data-driven testing**, **dynamic payloads**, and **structured reporting**—perfect for building robust REST API test frameworks in Java.  
