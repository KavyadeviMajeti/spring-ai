
FLOW:
1. User sends the query to spring ai
2. we already attach the available Tools to the chatClient
3. so while spring ai application call ai models with chatClient 
4. Ai models get the QUERY & TOOLS AVAILBLE
5. LLM model Makes the decision whether our application needs the tool calling ,avaible form current tools
6. if requires tool calling ,sent that corresponding TOOL nAME,PARAMETS TO  spring ai
7. Spring AI then performs ToolCalling  and returns response  to  LLM MODEL
8. LLM MODEL process it and returns the final result for that request to User
9. if no ToolCalling is used then then request form user=>spring ai=>LLM model =>spring =>user
