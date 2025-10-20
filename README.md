# 🏭 SimpleSQCApp — Data-Driven Batch Acceptance Tool

Welcome to **SimpleSQCApp**, where statistics finally earn their paycheck.

This little JavaFX desktop application helps *manufacturing enterprises* decide whether to *accept or reject* a batch based on good old **hypothesis testing** and **confidence intervals** — no spreadsheets, no chaos, just math doing its job.

## 💡 What’s the Idea?

You’ve got production samples.  
You’ve got a target value.  
You want to know if your process is actually hitting that target or just pretending to.  

So SimpleSQCApp:
1. Takes your sample data from a CSV file 📄  
2. Calculates mean, standard deviation, and confidence interval 🎯  
3. Checks if your target lies within that range   
4. Drops a clear verdict: **ACCEPTED** (good job) or **REJECTED** (time to yell at QA)

All wrapped up in a smooth JavaFX GUI — because if you’re gonna do stats, at least make it look cool.
## Tech Stack
- **Language:** Java 17+
- **UI Framework:** JavaFX 17
- **Build Tool:** Maven
- **Core Concept:** Null Hypothesis Testing + Confidence Intervals  
- **CSV Parser:** Apache Commons CSV  
- **Packaging:** JavaFX Maven Plugin / jlink for standalone runtime  

## How it works
Here’s what happens when you run the app:

1. **Setup Phase:**  
   Enter your *target value* and *confidence level* (90%, 95%, 99%).  

2. **Sampling Phase:**  
   Import your CSV file. It should look like this:
Product Name,Target Value,Confidence Level,Sample Value
Widget-A,50,95%,49.5
Widget-A,50,95%,50.1
Widget-A,50,95%,49.9
...


3. **Analysis Phase:**  
- The app reads all your sample values.
- It computes:
  - Mean
  - Standard Deviation
  - Confidence Interval using `t-distribution`
- If your target falls inside the interval → ✅ **ACCEPTED**
- Otherwise → ❌ **REJECTED**

4. **Result View:**  
Displays verdict + reason + statistical summary.

Example output:
VERDICT: ACCEPTED ✅
Target 50.0 is INSIDE 95% CI [49.7, 50.2]
Sample Size: 20 | Mean: 49.95 | StdDev: 0.15

## The Math (for the curious)

We use the t-distribution since most manufacturing samples are small.

Formula:
`
CI= mean ± (t * (stddev / √n))
`

## Running the App



### Step 1 — Clone it
```bash
~ git clone https://github.com/<your-username>/SimpleSQCApp.git
~ cd SimpleSQCApp
```

### Step 2 — Build it
```
~ mvn clean package
```

### Step 3 — Run it
```
~ mvn javafx:run
```

## Author

- Saurav Pathare
CSE Student | AIML Enthusiast | Builder of Useful Chaos
If you found this useful, drop a ⭐ on the repo — it’s free dopamine.

## License

[MIT](https://choosealicense.com/licenses/mit/)
 — use it, break it, remix it.

*Just don’t blame me if your batch fails QA.*

