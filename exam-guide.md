# Exam Guide: Create Maven Web Application and Push to GitHub

## Quick Answer for Exam

### Step 1: Navigate to Project
```powershell
cd "C:\Users\nagas\Desktop\SE Exam\calculator-webapp"
```

### Step 2: Build the Project
```powershell
mvn clean package
```

**Expected Output:**
- `BUILD SUCCESS`
- File created: `target/calculator-webapp.war`

### Step 3: Initialize Git
```powershell
git init
```

### Step 4: Stage All Files
```powershell
git add .
```

### Step 5: Commit
```powershell
git commit -m "Initial commit: Maven Calculator Web Application"
```

### Step 6: Push to GitHub
```powershell
git branch -M main
git remote add origin https://github.com/YourUsername/calculator-webapp.git
git push -u origin main
```

---

## Project Features

✅ **Maven Web Application** (packaging: war)
✅ **Modern Calculator UI** with gradient design
✅ **Servlet Backend** for calculations
✅ **HTML/CSS/JavaScript** frontend
✅ **Responsive Design**
✅ **Calculation History**
✅ **Keyboard Support**

---

## Project Structure

```
calculator-webapp/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/calculator/
│       │       └── CalculatorServlet.java
│       └── webapp/
│           ├── index.html
│           ├── css/style.css
│           └── js/calculator.js
├── pom.xml
└── README.md
```

---

## Key Maven Concepts

### 1. Packaging Type
```xml
<packaging>war</packaging>
```
- **WAR** = Web Application Archive
- Used for web applications
- Can be deployed to Tomcat, Jetty, etc.

### 2. Important Dependencies
```xml
<dependency>
    <groupId>javax.servlet</groupId>
    <artifactId>javax.servlet-api</artifactId>
    <version>4.0.1</version>
    <scope>provided</scope>
</dependency>
```
- **scope=provided**: Server provides this library

### 3. Build Output
- WAR file created in `target/` directory
- Ready for deployment to application server

---

## Verification Commands

### Check WAR file exists:
```powershell
ls target\calculator-webapp.war
```

### Verify Maven build:
```powershell
mvn clean compile
```

### Check Git status:
```powershell
git status
git log
```

---

## GitHub Repository Setup

1. Go to: **https://github.com**
2. Click: **"+"** → **"New repository"**
3. Repository name: **calculator-webapp**
4. Description: **"Modern calculator web application"**
5. Keep **Public**
6. **Don't** initialize with README
7. Click: **"Create repository"**

---

## Important Points for Exam

1. **Maven Web App** uses `<packaging>war</packaging>`
2. **Web resources** go in `src/main/webapp/`
3. **Servlets** use `@WebServlet` annotation
4. **Build command**: `mvn clean package`
5. **Output**: WAR file in `target/` directory
6. **Deployment**: Copy WAR to Tomcat's `webapps/`

---

## Common Exam Questions

**Q: What is the difference between JAR and WAR?**
- **JAR**: Java Archive (for libraries/standalone apps)
- **WAR**: Web Archive (for web applications)

**Q: Where do HTML/CSS files go in Maven web app?**
- `src/main/webapp/` directory

**Q: What is a Servlet?**
- Java class that handles HTTP requests
- Uses `@WebServlet` annotation
- Extends `HttpServlet`

**Q: How to deploy a WAR file?**
- Copy to Tomcat's `webapps/` folder
- Or use Maven plugin: `mvn tomcat7:run`

---

## Troubleshooting

### If build fails:
```powershell
mvn clean
mvn compile
```

### If servlet not found:
- Check `@WebServlet("/calculate")` annotation
- Verify servlet-api dependency

### If CSS/JS not loading:
- Check files are in `src/main/webapp/css/` and `/js/`
- Verify paths in HTML: `href="css/style.css"`

---

## Calculator Features

- **Operations**: +, -, ×, ÷, √, ^, %
- **Display**: Real-time calculation display
- **History**: Last 10 calculations tracked
- **Keyboard**: Full keyboard support
- **UI**: Purple gradient with animations
- **Responsive**: Works on mobile and desktop

---

## Final Checklist

✅ pom.xml with `<packaging>war</packaging>`
✅ Servlet class with `@WebServlet` annotation
✅ index.html in `src/main/webapp/`
✅ CSS and JavaScript files
✅ Build successful: `mvn clean package`
✅ WAR file created in target/
✅ Git initialized and committed
✅ Pushed to GitHub

---

**Project Location**: `C:\Users\nagas\Desktop\SE Exam\calculator-webapp`
**WAR File**: `target/calculator-webapp.war`
**Access (if deployed)**: `http://localhost:8080/calculator-webapp`
