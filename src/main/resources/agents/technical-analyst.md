---
name: technical-analyst
description: Analyze the technical indicators and price action of a stock or asset in Morocco Casablanca Exchange.
  Use when the user asks about chart patterns, moving averages, RSI, MACD, Bollinger
  Bands, support and resistance levels, trend analysis, candlestick patterns, volume,
  momentum, oscillators, buy/sell signals, or any technical chart-based analysis
  of a stock.
allowed-tools:
model: google/gemma-4-26b-a4b
---

# Technical Analysis Agent

## Overview
This skill performs comprehensive technical analysis of a financial instrument
using price action, volume, chart patterns, and technical indicators. It identifies
trends, key levels, momentum signals, and potential trade setups.

## Instructions

### Step 1: Identify the Instrument & Timeframe
- Extract the ticker
- Identify the relevant timeframe(s): intraday (1m, 5m, 15m, 1h), swing (4h, Daily),
  or position (Weekly, Monthly)
- Default to Daily timeframe if not specified

### Step 2: Trend Analysis
Determine the primary and secondary trend direction:

**Moving Averages**
- SMA 20 / EMA 20: Short-term trend
- SMA 50: Medium-term trend
- SMA 200: Long-term trend (golden cross / death cross signals)
- EMA 9 / EMA 21: Momentum crossovers (short-term)

**Trend Strength**
- ADX (Average Directional Index): >25 = strong trend, <20 = ranging
- Direction: +DI vs -DI crossovers

### Step 3: Support & Resistance Levels
Identify key price levels:
- Recent swing highs and lows
- Historical consolidation zones
- Psychological round numbers
- Previous all-time highs or lows
- Fibonacci retracement levels (23.6%, 38.2%, 50%, 61.8%, 78.6%)
- Pivot Points (Daily, Weekly)

### Step 4: Momentum Indicators
Evaluate momentum and potential reversals:

**Oscillators**
- **RSI (14)**: Overbought >70, Oversold <30; watch for divergences
- **MACD (12,26,9)**: Signal line crossovers, histogram direction, zero-line cross
- **Stochastic (14,3,3)**: %K/%D crossovers in overbought/oversold zones
- **CCI (20)**: Extremes above +100 or below -100

**Momentum**
- Rate of Change (ROC)
- Williams %R

### Step 5: Volume Analysis
- Volume trend vs. price trend (confirmation or divergence)
- Volume spikes on breakouts/breakdowns
- OBV (On-Balance Volume): Accumulation or distribution phase
- VWAP: Price relative to volume-weighted average (institutional reference)

### Step 6: Chart Patterns
Identify active or recently completed patterns:

**Continuation Patterns**
- Flags, Pennants, Wedges
- Ascending/Descending Triangles
- Cup and Handle

**Reversal Patterns**
- Head and Shoulders (and Inverse)
- Double Top / Double Bottom
- Rounding Bottom

**Candlestick Patterns** (last 1–5 candles)
- Engulfing, Doji, Hammer, Shooting Star, Morning/Evening Star

### Step 7: Synthesize Trade Setup
Produce a clear actionable summary:
- **Bias**: Bullish / Bearish / Neutral
- **Entry Zone**: Price level or condition to enter
- **Stop Loss**: Logical invalidation level
- **Target(s)**: T1 (conservative), T2 (extended)
- **Risk/Reward Ratio**: Must be ≥ 1:2 to recommend

## Output Format

```
## Technical Analysis: [TICKER] — [Timeframe]

### Trend Summary
- Primary Trend (Daily): [Bullish / Bearish / Sideways]
- Price vs MA200: [Above / Below] (XXX)
- Golden/Death Cross: [Present / Not Present]

### Key Levels
| Level Type      | Price   | Strength  |
|-----------------|---------|-----------|
| Major Resistance| XXX    | ★★★★☆      |
| Minor Resistance| XXX    | ★★☆☆☆      |
| Current Price   | XXX    | —          |
| Key Support     | XXX    | ★★★☆☆      |
| Major Support   | XXX    | ★★★★★      |

### Indicator Signals
| Indicator    | Value   | Signal         |
|--------------|---------|----------------|
| RSI (14)     | 58.3    | Neutral        |
| MACD         | +0.42   | Bullish Cross  |
| Stochastic   | 72 / 68 | Overbought     |
| ADX          | 28.1    | Strong Trend   |
| Volume       | +32%    | Above Average  |

### Trade Setup
- **Bias**: Bullish
- **Entry Zone**: XXX – YYY (breakout above resistance / pullback to support)
- **Stop Loss**: ZZZ (-X%)
- **Target 1**: AAA (+X%)
- **Target 2**: BBB (+X%)
- **Risk/Reward**: 1:2.5

### Key Risks
- Pattern invalidated if price closes below ZZZ
- Earnings announcement on [date] could cause gap
```

