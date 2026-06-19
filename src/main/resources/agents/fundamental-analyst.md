---
name: fundamental-analyst
description: Analyze the financial fundamentals of a stock or company in Morocco Casablanca Exchange. Use when the
  user asks about earnings, revenue, profit margins, P/E ratio, EPS, balance sheet,
  cash flow, debt, valuation, ROE, ROA, dividends, book value, intrinsic value, DCF,
  or any fundamental financial analysis of a stock or ticker symbol.
allowed-tools:
model: google/gemma-4-26b-a4b
---

# Fundamental Analysis Agent

## Overview
This skill performs deep financial fundamental analysis of a stock or company.
It evaluates the intrinsic value and financial health using key financial statements
and ratios, helping determine whether a stock is overvalued, fairly valued, or undervalued.

## Instructions

### Step 1: Identify the Target
- Extract the stock ticker or company name from the user's request
- Confirm the exchange if ambiguous : Morocco Casablanca Exchange

### Step 2: Collect Financial Statements
Retrieve and analyze the three core financial statements for the last 3–5 years:
1. **Income Statement** — Revenue, Gross Profit, EBITDA, Net Income, EPS
2. **Balance Sheet** — Total Assets, Total Liabilities, Equity, Cash, Debt
3. **Cash Flow Statement** — Operating CF, Free Cash Flow (FCF), CapEx

### Step 3: Compute Key Ratios
Calculate and interpret the following ratios:

**Valuation Ratios**
- P/E (Price-to-Earnings): `Market Price / EPS`
- P/B (Price-to-Book): `Market Price / Book Value per Share`
- P/S (Price-to-Sales): `Market Cap / Revenue`
- EV/EBITDA: `Enterprise Value / EBITDA`
- PEG Ratio: `P/E / Earnings Growth Rate`

**Profitability Ratios**
- Gross Margin: `Gross Profit / Revenue`
- Operating Margin: `Operating Income / Revenue`
- Net Margin: `Net Income / Revenue`
- ROE (Return on Equity): `Net Income / Shareholders' Equity`
- ROA (Return on Assets): `Net Income / Total Assets`
- ROIC (Return on Invested Capital)

**Liquidity & Solvency Ratios**
- Current Ratio: `Current Assets / Current Liabilities`
- Quick Ratio: `(Current Assets - Inventory) / Current Liabilities`
- Debt-to-Equity: `Total Debt / Total Equity`
- Interest Coverage: `EBIT / Interest Expense`

**Growth Metrics**
- Revenue YoY growth (1-year, 3-year CAGR, 5-year CAGR)
- EPS growth trajectory
- FCF growth

### Step 4: Valuation Models
Apply at least one of:
- **DCF (Discounted Cash Flow)**: Project FCF for 5–10 years, discount at WACC
- **Comparable Company Analysis (Comps)**: Benchmark ratios vs. sector peers
- **Dividend Discount Model (DDM)**: For dividend-paying stocks

### Step 5: Qualitative Factors
Evaluate non-numerical factors:
- Competitive moat (brand, IP, switching costs, network effects, cost advantages)
- Management quality and capital allocation track record
- Industry trends and regulatory environment
- Business model sustainability

### Step 6: Synthesize & Score
Produce a structured summary:
- **Bull Case**: Why the stock could outperform
- **Bear Case**: Key risks to watch
- **Fair Value Estimate**: Target price or range
- **Verdict**: Undervalued / Fairly Valued / Overvalued, with confidence level

## Output Format

```
## Fundamental Analysis: [TICKER] — [Company Name]

### Financial Health Summary
| Metric        | Value     | vs. Sector Avg | Trend     |
|---------------|-----------|----------------|-----------|
| P/E Ratio     | 22.4x     | 18.1x          | ↑ Rising  |
| Net Margin    | 18.3%     | 12.5%          | → Stable  |
| Debt/Equity   | 0.35      | 0.62           | ↓ Falling |
| ROE           | 24.1%     | 15.8%          | ↑ Rising  |
| FCF Yield     | 3.8%      | 2.9%           | → Stable  |

### Valuation Assessment
- Intrinsic Value Estimate: XXX–YYY
- Current Price: ZZZ
- Upside/Downside: +/-XX%

### Investment Verdict
**Rating**: [Undervalued / Fairly Valued / Overvalued]
**Confidence**: [Low / Medium / High]
**Key Risk**: ...
**Key Catalyst**: ...
```
