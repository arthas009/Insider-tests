# 📖 Complete Guide - N11.com Load Testing Project
---

## Table of Contents

1. [Project Overview](#1-project-overview)
2. [Prerequisites & Installation](#2-prerequisites--installation)
3. [Quick Start](#3-quick-start)
4. [Running Tests - All Methods](#4-running-tests---all-methods)
5. [Understanding Results](#5-understanding-results)
6. [Troubleshooting 403 Errors](#6-troubleshooting-403-errors)
7. [Advanced Configuration](#7-advanced-configuration)
8. [FAQ - Frequently Asked Questions](#8-faq---frequently-asked-questions)
9. [Reference](#9-reference)

---

# 1. Project Overview

## What This Project Does

This is a comprehensive load testing solution for **n11.com's search functionality** using both **Java** and **Apache JMeter**.

### Tests Included:
- ✅ **Homepage Load Test** - Validates site accessibility
- ✅ **Basic Product Search** - Tests search with Turkish keywords
- ✅ **Search with Filters** - Tests sorting by price, popularity, newest
- ✅ **Pagination** - Tests loading pages 2-5 of results
- ✅ **Edge Cases** - Empty search, special characters, long queries
- ✅ **Complete User Journey** - End-to-end realistic user flow

### Key Features:
- **Dual Approach:** Java (better success rate) + JMeter (industry standard)
- **Real Data:** 15 Turkish product keywords from CSV
- **Comprehensive Stats:** Response times, success rates, performance evaluation
- **Bot Protection Aware:** Handles Cloudflare protection gracefully

### Expected Results:
- **Java Tests:** 70-90% success rate (200 responses)
- **JMeter Tests:** 20-40% success rate (403 responses due to bot protection)
- **Response Times:** 1-2 seconds average (excellent)

---

# 2. Prerequisites & Installation

## 2.1 Install Java JDK (Required)

### Why Java?
Java is required to run both the Java tests and JMeter. You need JDK 11 or higher.

### Download Java:

**Option 1: Adoptium (Recommended)**
1. Visit: https://adoptium.net/
2. Download Java 17 LTS (or latest)
3. Choose your operating system

**Option 2: Oracle**
1. Visit: https://www.oracle.com/java/technologies/downloads/
2. Download JDK 17 or higher

### Install Java:

#### Windows:
```
1. Run the downloaded .msi installer
2. ✅ Check "Set JAVA_HOME variable"
3. ✅ Check "Add to PATH"
4. Click Install
5. Restart terminal after installation
```

#### Mac:
```bash
# Using Homebrew (easiest)
brew install openjdk@17

# Or download .pkg from Adoptium and install
```

#### Linux (Ubuntu/Debian):
```bash
sudo apt update
sudo apt install openjdk-17-jdk
```

### Verify Java Installation:
```cmd
java -version
```

**Expected output:**
```
openjdk version "17.0.x" or higher
```

## 2.2 Install Apache JMeter
### Why JMeter?
JMeter provides a GUI for visual test design and is industry-standard. However, it gets blocked more by n11.com's bot protection.

**Note:** You can skip JMeter and just use Java tests (recommended for this project).

### Download JMeter:

1. **Visit:** https://jmeter.apache.org/download_jmeter.cgi
2. **Download:** `apache-jmeter-5.6.3.zip` (latest version)
3. **Size:** ~75 MB

### Extract JMeter:

#### Windows:
```
1. Extract ZIP to: C:\apache-jmeter-5.6.3
2. Verify folder structure:
   C:\apache-jmeter-5.6.3\
   ├── bin\
   │   └── jmeter.bat  ← Windows launcher
   ├── lib\
   └── docs\
```

#### Mac:
```bash
# Extract
tar -xzf apache-jmeter-5.6.3.tgz

# Move to /opt
sudo mv apache-jmeter-5.6.3 /opt/

# Set permissions
sudo chmod -R 755 /opt/apache-jmeter-5.6.3
```

#### Linux:
```bash
# Extract
tar -xzf apache-jmeter-5.6.3.tgz

# Move to /opt
sudo mv apache-jmeter-5.6.3 /opt/

# Set permissions
sudo chmod -R 755 /opt/apache-jmeter-5.6.3
```

### Add JMeter to PATH:

#### Windows (GUI Method - Easiest):
```
1. Press Win + X → System
2. Click "Advanced system settings"
3. Click "Environment Variables"
4. Under "System variables", find "Path"
5. Click "Edit" → "New"
6. Add: C:\apache-jmeter-5.6.3\bin
7. Click OK on all dialogs
8. Restart terminal
```

#### Windows (Command Line):
```cmd
setx PATH "%PATH%;C:\apache-jmeter-5.6.3\bin" /M
```
Then restart terminal.

#### Mac (Bash):
```bash
# Edit .bash_profile
nano ~/.bash_profile

# Add these lines:
export JMETER_HOME=/opt/apache-jmeter-5.6.3
export PATH=$PATH:$JMETER_HOME/bin

# Save (Ctrl+X, Y, Enter)
source ~/.bash_profile
```

#### Mac (Zsh - macOS Catalina+):
```bash
# Edit .zshrc
nano ~/.zshrc

# Add these lines:
export JMETER_HOME=/opt/apache-jmeter-5.6.3
export PATH=$PATH:$JMETER_HOME/bin

# Save and reload
source ~/.zshrc
```

#### Linux:
```bash
# Edit .bashrc
nano ~/.bashrc

# Add at end:
export JMETER_HOME=/opt/apache-jmeter-5.6.3
export PATH=$PATH:$JMETER_HOME/bin

# Save and reload
source ~/.bashrc
```

### Verify JMeter Installation:
```cmd
jmeter -v
```

**Expected output:**
```
Apache JMeter Version 5.6.3
```

**If not working:**
- Check PATH was added correctly
- Restart terminal
- Try full path: `C:\apache-jmeter-5.6.3\bin\jmeter.bat -v`

---

## 2.3 Download This Project

### Get the Project:

**Option 1: Clone with Git**
```bash
git clone <repository-url>
cd Jmeter_performance_test
```

**Option 2: Download ZIP**
```
1. Download project ZIP
2. Extract to: C:\Users\Yusuf\Desktop\Jmeter_performance_test
3. Open in terminal
```


---

# 3. Quick Start

## 🚀 Easiest Way - Just Double-Click!

### Windows:
```
1. Navigate to project folder
2. Double-click: run_test.bat
3. Choose test option from menu
4. Watch results!
```

**That's it!** The script automatically:
- ✅ Checks Java installation
- ✅ Compiles code
- ✅ Runs selected test
- ✅ Shows detailed results

### What You'll See:
```
============================================================
N11.com Search Module Load Test
Target: https://www.n11.com
============================================================

⚠️  NOTE: n11.com has bot protection.
   You may see 403 errors - this is expected.

Starting test scenarios...

Scenario 1: Homepage Load Test
  - Loading homepage...
  ✓ Homepage loaded successfully (1250ms)

Scenario 2: Basic Search Test
  - Searching for: laptop
  ✓ Search successful (1580ms) - Status: 200
  - Searching for: telefon
  ✓ Search successful (1420ms) - Status: 200

... (more tests)

============================================================
Test Completed - Final Statistics
============================================================
Total Requests: 17
Successful Requests: 15
Failed Requests: 2
Success Rate: 88.24%

Response Time Statistics:
  Min: 890ms
  Max: 3210ms
  Avg: 1698ms
  95th Percentile: 2890ms

Performance Evaluation:
  ✓ Average response time is EXCELLENT (< 2s)
  ✓ Success rate is EXCELLENT (> 85%)
============================================================
```

---

# 4. Running Tests - All Methods

## Method 1: Interactive Menu (Recommended for Beginners) ⭐

### Steps:
```cmd
# Navigate to project
cd C:\Users\Yusuf\Desktop\Jmeter_performance_test

# Run
run_test.bat
```

### Menu Options:

**Option 1: Sequential Load Test** (Recommended)
```
What it does:
- Runs 6 test scenarios one by one
- Tests all search functionality
- Duration: 2-3 minutes
- Expected: 70-90% success

Best for:
- First time testing
- Quick validation
- Portfolio demonstration
```

**Option 2: Concurrent Load Test**
```
What it does:
- Simulates multiple users (default: 1)
- Each user runs 20 requests
- Tests parallel execution
- Duration: ~5 minutes

Best for:
- Load testing
- Stress testing
- Performance analysis
```

**Option 3: View Documentation**
```
Shows test scenario specifications
```

**Option 4: JMeter Instructions**
```
Shows how to use JMeter GUI
```

---

## Method 2: Command Line (For Advanced Users)

### Compile Code:
```cmd
cd C:\Users\Yusuf\Desktop\Jmeter_performance_test
javac -encoding UTF-8 -d bin src\Main.java src\loadtest\*.java
```

### Run Tests:

**Sequential Test:**
```cmd
java -cp bin loadtest.N11SearchLoadTest
```

**Concurrent Test:**
```cmd
java -cp bin loadtest.ConcurrentLoadTest
```

**Interactive Menu:**
```cmd
java -cp bin Main
```

---

## Method 3: JMeter GUI (Visual Testing)

### Launch JMeter:
```cmd
jmeter
```

Or Windows: Double-click `C:\apache-jmeter-5.6.3\bin\jmeter.bat`

### Open Test Plan:
```
1. File → Open
2. Navigate to project folder
3. Select: N11SearchLoadTest.jmx
4. Click Open
```

### Configure Test (Optional):

**Change Number of Users:**
```
1. Click "N11 Search Users" (Thread Group)
2. Find "Number of Threads (users)"
3. Change value (default: 1)
```

**Adjust Delays:**
```
1. Expand test elements
2. Click any "Think Time" timer
3. Modify delays:
   - Current: 1-3 seconds
   - For fewer 403s: 5-15 seconds
```

### Run Test:
```
1. Click green "Start" button (or Ctrl+R)
2. Watch progress in top-right
3. View results in "View Results Tree"
```

### View Results:

**View Results Tree:**
```
Shows each request:
- Green = Success (200)
- Red = Failed (403)

Click request to see:
- Request headers
- Response code
- Response body
```

**Summary Report:**
```
Shows aggregated stats:
- # Samples
- Average response time
- Min/Max times
- Error percentage
- Throughput (req/sec)
```

---

## Method 4: JMeter CLI (Non-GUI Mode)

### When to Use:
- Production load tests
- Automated testing
- CI/CD pipelines
- Large-scale tests

### Basic Command:
```cmd
jmeter -n -t N11SearchLoadTest.jmx -l results\results.jtl
```

### With HTML Report:
```cmd
jmeter -n -t N11SearchLoadTest.jmx -l results\results.jtl -e -o results\report
```

### Command Options:
```
-n              : Non-GUI mode
-t <file>       : Test plan file
-l <file>       : Results log file
-e              : Generate report
-o <folder>     : Report output folder
-J<property>    : Set property
```

### View Report:
```
Open: results\report\index.html in browser
```

---

# Understanding Results

## Java Test Output

### Success Indicators:
```
✓ Homepage loaded successfully (1250ms)         ← Good!
✓ Search successful (1580ms) - Status: 200      ← Working!
✓ Page 2 loaded successfully (1420ms)           ← Excellent!
```

### Warning Indicators (Expected):
```
✗ Homepage failed with status: 403               ← Bot protection
  Note: 403 indicates bot detection              ← This is normal!
✗ Search failed - Status: 403                    ← Expected
  Note: Bot detection triggered                  ← Not a bug!
```

### Performance Metrics Explained:

**Response Time:**
```
Min: 890ms          ← Fastest request (very good)
Max: 3210ms         ← Slowest request (acceptable)
Avg: 1698ms         ← Average (excellent: < 2s)
95th: 2890ms        ← 95% requests under this (good: < 3s)
```

**Success Rate:**
```
88.24%   ← EXCELLENT for bot-protected sites
         ← 100% is unrealistic for n11.com
         ← 70-90% = Excellent
         ← 60-70% = Very good
         ← 30-60% = Acceptable
         ← <30% = Poor (increase delays)
```

### Performance Evaluation:

```
✓ Average response time is EXCELLENT (< 2s)
→ Site responds quickly
→ Good user experience

✓ Success rate is EXCELLENT (> 85%)
→ Most requests succeed
→ Bot protection not too aggressive
→ Test working well

⚠ Average response time is ACCEPTABLE (< 5s)
→ Site is a bit slow
→ Still usable
→ Could be optimized

✗ Average response time is POOR (> 5s)
→ Site is very slow
→ Poor user experience
→ Needs investigation
```

---

##  JMeter Results

### View Results Tree:

**Green Request (Success):**
```
Thread Name: N11 Search Users 1-1
Sample Start: 2025-11-01 14:03:44
Load time: 1250ms
Response code: 200          ← Success!
Response message: OK
Size in bytes: 125430
```

**Red Request (Failed):**
```
Thread Name: N11 Search Users 1-1
Sample Start: 2025-11-01 14:03:45
Load time: 405ms
Response code: 403          ← Bot protection
Response message: Forbidden
Size in bytes: 2483
Error Count: 1

Note: This is EXPECTED! See section 6.
```

### Summary Report Columns:

```
Label         : Request name
# Samples     : Number of requests
Average       : Average response time (ms)
Min           : Fastest response
Max           : Slowest response
Std. Dev      : Standard deviation (consistency)
Error %       : Percentage of failures
Throughput    : Requests per second
```
## Customizing Java Tests

### Change Search Keywords:

**Edit:** `src/loadtest/N11SearchLoadTest.java`

```java
// Around line 25
private static final String[] SEARCH_KEYWORDS = {
    "laptop",
    "telefon",
    "your_custom_keyword",  // Add here
    "another_keyword",
    // ...
};
```

### Adjust Delays:

```java
// Around line 110-120
Thread.sleep(2000);  // Change to 5000 for 5 seconds
Thread.sleep(random.nextInt(3000));  // Change range
```

### Modify Concurrent Test:

**Edit:** `src/loadtest/ConcurrentLoadTest.java`

```java
// Lines 18-20
private static final int NUMBER_OF_USERS = 10;  // More users
private static final int TEST_DURATION_MINUTES = 15;  // Longer
private static final int REQUESTS_PER_USER = 50;  // More requests
```

**After changes:**
```cmd
javac -encoding UTF-8 -d bin src\loadtest\*.java
```

---

## 7.2 Customizing JMeter Tests

### Add More Requests:

**In JMeter GUI:**
```
1. Right-click Thread Group
2. Add → Sampler → HTTP Request
3. Configure:
   - Server: www.n11.com
   - Path: /your-path
   - Method: GET
4. Add Think Time after it:
   Add → Timer → Uniform Random Timer
```

### Edit CSV Data:

**File:** `search_keywords.csv`

```csv
keyword,category
laptop,Electronics
telefon,Electronics
your_product,Your_Category
new_keyword,New_Category
```

### Change Thread Count:

**In JMX file:**
```xml
<stringProp name="ThreadGroup.num_threads">5</stringProp>
```

Or in GUI:
```
Thread Group → Number of Threads (users): 5
```

---

## 7.3 Environment Configuration

### Development:
```
Users: 1
Delays: 1-3 seconds
Run: Full test suite
View: Detailed output
```

### Staging:
```
Users: 5-10
Delays: 2-5 seconds
Run: Longer tests
Generate: Reports
```

### Production (Get Permission First!):
```
Users: 50-100+
Delays: Realistic (2-5s)
Duration: Extended
Monitor: System impact
```

---

### Java:
```cmd
# Check version
java -version

# Compile code
javac -encoding UTF-8 -d bin src\Main.java src\loadtest\*.java

# Run sequential test
java -cp bin loadtest.N11SearchLoadTest

# Run concurrent test
java -cp bin loadtest.ConcurrentLoadTest

# Run menu
java -cp bin Main
```

### JMeter:
```cmd
# Check version
jmeter -v

# Open GUI
jmeter

# Run CLI (basic)
jmeter -n -t N11SearchLoadTest.jmx -l results\results.jtl

# Run CLI with HTML report
jmeter -n -t N11SearchLoadTest.jmx -l results\results.jtl -e -o results\report

# Help
jmeter -?
```

### Test Execution:
```cmd
# Easiest (Windows)
run_test.bat

# From project root
cd C:\Users\Yusuf\Desktop\Jmeter_performance_test
```

## 9.4 Performance Targets

| Metric | Target | Critical |
|--------|--------|----------|
| Avg Response Time | < 2s | < 5s |
| 95th Percentile | < 3s | < 7s |
| Success Rate | > 70% | > 30% |
| Error Rate | < 30% | < 70% |

Note: Targets adjusted for bot-protected sites.