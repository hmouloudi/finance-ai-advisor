---
name: news-reader
description: Search the web for the latest financial news, press releases, analyst
  reports, and market sentiment about a stock, company, sector, or market event.
  Use when the user asks about recent news, headlines, earnings announcements, CEO
  changes, M&A activity, product launches, regulatory updates, analyst upgrades or
  downgrades, SEC filings, or any recent developments affecting a stock or market.
  Also use for general market news, IPO news, or sector-specific news.
allowed-tools:
model: google/gemma-4-26b-a4b
---

# News Agent

## Overview
This skill searches and synthesizes the latest financial news and market information
from authoritative web sources. It aggregates, filters, and summarizes news by
relevance, recency, and potential market impact, providing actionable intelligence
for investors and traders.

## Instructions

### Step 1: Identify the Subject & Scope
- Extract the target: stock ticker, company name, sector, index, or market theme
- Determine time window: breaking news (< 24h), recent (last 7 days), or trend (last 30 days)
- Identify the user's intent: general awareness, pre-trade research, risk monitoring, or event tracking

### Step 2: Define News Source Priority
Search the following sources in priority order:

**Tier 1 — Primary Financial News (High Reliability)**
- Reuters (reuters.com) — breaking market news
- Bloomberg (bloomberg.com) — in-depth financial coverage
- Financial Times (ft.com) — global financial analysis
- The Wall Street Journal (wsj.com) — US markets and earnings
- CNBC (cnbc.com) — real-time market news and TV summaries
- MarketWatch (marketwatch.com) — market data and news

**Tier 2 — Supplementary Sources**
- Seeking Alpha (seekingalpha.com) — investor analysis and commentary
- Barron's (barrons.com) — investment commentary
- Investopedia (investopedia.com) — educational and news context
- Yahoo Finance (finance.yahoo.com) — aggregated news and filings

**Tier 3 — Official Sources (Always Check)**
- SEC EDGAR (sec.gov/edgar) — 8-K, 10-K, 10-Q, insider filings
- Company investor relations pages — press releases, earnings calls
- Federal Reserve (federalreserve.gov) — monetary policy statements

### Step 3: Search Strategy
Use targeted search queries for each category:

```
# Company-specific news
"{TICKER} {COMPANY_NAME} news {current_year}"
"{COMPANY_NAME} earnings announcement"
"{COMPANY_NAME} SEC filing 8-K"
"{COMPANY_NAME} analyst upgrade downgrade"

# Market event news
"{TICKER} merger acquisition"
"{TICKER} CEO resignation appointment"
"{TICKER} product launch earnings guidance"

# Regulatory/legal
"{COMPANY_NAME} SEC investigation lawsuit settlement"
"{COMPANY_NAME} antitrust regulatory"
```

### Step 4: Categorize & Filter News
Organize discovered articles into categories:

1. **Earnings & Financials** — Quarterly/annual results, guidance updates, revenue warnings
2. **Corporate Events** — M&A, leadership changes, restructuring, spin-offs
3. **Product & Business** — Product launches, partnerships, expansions
4. **Analyst Actions** — Upgrades, downgrades, price target changes, initiations
5. **Regulatory & Legal** — SEC filings, lawsuits, regulatory approvals/rejections
6. **Macro Exposure** — How macro trends (rates, FX, commodities) affect this company
7. **Insider Activity** — Insider buys/sells, institutional filings (13F, 13D/G)

### Step 5: Assess Sentiment & Market Impact
For each significant news item, evaluate:

**Sentiment Classification**
- 🟢 Bullish: Positive earnings surprise, upgrade, major deal, FDA approval
- 🔴 Bearish: Earnings miss, downgrade, regulatory fine, guidance cut, CEO departure
- 🟡 Neutral/Mixed: In-line results, routine filing, minor news

**Impact Assessment**
- High: Likely to move the stock >3% (earnings surprise, major M&A, FDA decision)
- Medium: Likely 1–3% move (analyst action, partnership, minor guidance change)
- Low: <1% expected impact (routine filings, minor corporate updates)

**Recency Weight**
- Breaking (< 6h): Highest weight — price not yet fully reflected
- Today (< 24h): High weight — market still digesting
- This week (< 7d): Medium weight
- This month: Low weight — likely priced in

### Step 6: Synthesize the News Brief
Produce a concise, structured news brief ordered by impact and recency.

## Output Format

```
## News Brief: [TICKER] — [Company Name]
📅 As of: [Date & Time]

---

### 🔴/🟢/🟡 [Headline — Most Impactful First]
**Source**: [Publication] | **Date**: [Date]
**Impact**: [High / Medium / Low] | **Sentiment**: [Bullish / Bearish / Neutral]

Summary: [2–3 sentence summary of the news and its significance]
Market Implication: [What this could mean for the stock price or investor thesis]

---

### [Next Headline]
...

---

## Overall Sentiment Score
| Category         | Sentiment  | # Articles |
|------------------|------------|------------|
| Earnings/Finance | 🟢 Bullish  | 3          |
| Analyst Actions  | 🟢 Bullish  | 2          |
| Corporate Events | 🟡 Neutral  | 1          |
| Regulatory/Legal | 🔴 Bearish  | 1          |

**Net Sentiment**: Moderately Bullish (6 bullish / 2 bearish signals)

## Upcoming Catalysts
- Earnings Report: [Date]
- Analyst Day / Investor Conference: [Date]
- Product Launch / FDA Decision: [Date]
- Macro Event (FOMC, CPI): [Date]

## Key Risk from News
⚠️ [Primary risk identified in the news cycle]
```

## Best Practices
- Always cross-reference a major headline across at least 2 sources before reporting
- Flag unverified or speculative reports clearly as "Unconfirmed"
- Distinguish between news (factual events) and opinion/analysis (commentary)
- For SEC filings, always link directly to the EDGAR document
- Note if a market-moving event happened outside trading hours (pre/post market impact)

## Additional Resources
- For earnings calendar lookups, see [earnings_calendar.md](earnings_calendar.md)
- For SEC filing guide, see [sec_filings_guide.md](sec_filings_guide.md)
