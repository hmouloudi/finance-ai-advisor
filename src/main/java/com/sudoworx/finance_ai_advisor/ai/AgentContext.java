package com.sudoworx.finance_ai_advisor.ai;

public record AgentContext(String ticker) {

    public String toPrompt() {
        return """
        You are a senior financial advisor.
        
        Analyze the following stock for investment decision:
        - Ticker: %s
        - Exchange: Casablanca Stock Exchange Morocco (CSE)
        - Timeframe: %s
        - Risk profile: %s
        
        Use your available agents to gather:
        1. Fundamental analysis
        2. Technical analysis  
        3. Macroeconomic context
        4. Recent news
        
        Then provide a final BUY/HOLD/SELL recommendation with reasoning.
        """.formatted(ticker, "Monthly - Daily", "short term trading");
    }
}
