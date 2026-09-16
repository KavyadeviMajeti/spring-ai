1.)LLM are STATELESS:
    ie. 1. They doesnot remember what we said earlier   
        2. Each interaction is treadted like fresh one
    
    ex: 1rst time request Hi i am kavya. ani isthe and next request lo what is my name ante ,it will not remember


2.) LLMs are Large Language Models (ie Trained on large amound of data,understand and give human readable language ,Models means learn from the data and form mathematical equation)

3.)How LLM gives us Answer?
user ->sends request to Chatgpt -->chatgpt adds some context(either by previous history or tool calling)--> and give the pompt to the Model 
Model->process the request and sends the response to Chatgpt->Chatgpt modifies some request and return to the user

Chatgpt acts as a Wrapper--> and give some memory /context to that prompt
But LLMs are STATELESS(does not remember anything)

4.)How to solve the Problem(ie LLM does NOT Remember anything),bexu 1rst i am kavya is request and gave resposne,later what is my name.it tells i dont't know it is NOT correct
Ans: (Making LLM to remember something) done by CHAT MEMORY ,CHATMEMORY REPOSITORY

NOTE: using CHAT MEMORY (I), CHATMEMORY REPOSITORY(I)=>makes LLMs STATEFUL

1) ChatMemory(I):
    =>decides what to store
    =>statergies:
        . Keep last N messages
        . Time period(how much time to store this info)
        .Within that token limit
2) ChatMemoryRepository(I):
    =>Storage Engine
    =>stores the data
    =>saves and reads the data

#-----------------------------------------------------------
CHAT MEMORY:

1. ChatMemory(ctrl+N search MessageWindowChatMemory default implementation class of ChatMemory,form there navigate to ChatMemory interface)
2. ChatMemory has the contract for storing and managing the converstations
3. Read about the 3 methods (add ,get ,clear)

MessageWindowChatMemory:(ctrl+N and type this class name and navigate to that class, It is the IMPLEMENTATION class of ChatMemory)

1. DefaultMaxMessages=20 enni messages gurtupettukovali
2. ChatMemoryRepository use chesi we save the  data

#--------------------------------------------------------------------------
CHAT MEMORY REPOSITORY(I) (ctrl+N ,search with name and navigate to that inferace):

1. storing and retriving the chat messages
2. contianting methods
     findConversationIds()->retriving the chatconverstaionIds(so that we can understand how many converstations arre stored in the chatMemory)
     findByConversationId(String conversationId)-->based on that converstationID it retrives the List of Messages associated with  that chatconversation ID
     saveAll()->save the messages with that converstation Id
     deleteByConversationId(String conversationId)->delete the converstations/messages associated witht that ID
3. Any implementation class of that ChatMemoryRepository (I) must implement all these methods


INMEMORY CHAT MEMORY REPOSITORY(C)->default Implemenataion class of the chat memory repository:
(Ctrl+N ,search by name and navigate to that class OR  ctrl+Alt+B on chatMEmoryRepository(I) will navigate to its implementation class)

1.used ConcurrentHashMap to store the data
2.it implemented all the methods of it's parent interface chatMemory
3.once go through the code and understand


Implementations of ChatMemoryRepository can be:
1.INMEMORY CHAT MEMORY REPOSITORY(C)
2.JDBC CHAT MEMORY REPOSITORY(C)
3. vector chat MEMORY REPOSITORY(C)

#----------------------------------------------------
ChatMemoryAdvisors: (Bring the corresponding memory to chatClient requests )

1.BaseChatMemoryAdvisor(I) -is the base for all chatMemory Advisors ->so all ChatMemoryImplementation classes must be implement all these methods.

2.MessageChatMemoryAdvisor(C)--> Add Messages along wiht roles in prompt
3.PromptChatMemoryAdvisor(C)-->Add Memory/Messages using Plain Text(some will no support Roles)
4.VectorStoreChatMemoryAdvisor(C)-->vector type memory used,in such cases it is used

#-------------------------------------------------------------
SUMMARY:

ChatMemoryRepository --> store/retrieve messages
ChatMemory -->	Manage conversation memory
ChatMemoryAdvisor -->Connect memory to ChatClient requests (Brings the corresponding data in the memory to the chatClient requests)

ChatMemoryRepository = Storage room
ChatMemory            = Librarian
ChatMemoryAdvisor     = Person who automatically brings the relevant books
LLM                   = Student reading the books

#-------------------------------------------------------------------------------

http://localhost:8080/statefull?q=my name is kavay&conversationId=12345 =>returns Response

http://localhost:8080/statefull?q=what is my name&conversationId=12345 =>you name is kavya

NOTE: converstationId must be SAME for both requests ->becux AIM: MAKING CONTEXT ACCESSIBLE ACROSS MULITPLE INTERACTIONS(NOT FOR MULTIPLE USERS)

new SimpleLoggerAdvice()(alogn with degub level)--->helps us to know the request that actually seneded to model and response recieved form mode

Due to MessageChatMemoryAdvisor =>it adds CONTEXT(like system,user,assistant messages fo previous messages to this chat) =>so that only LLM can get the context acroos multiple interactions

#----------------------------------------------------------------------------------------------------

Summary of how the code make the context avaible across mulitple interactions:

ChatMemory stores previous user and AI messages.
MessageChatMemoryAdvisor retrieves those messages before calling the LLM.
conversationId tells it which conversation's memory to retrieve.
The advisor adds the old messages + your new question to the LLM prompt.
After the response, the new user + AI messages are stored back in memory.

FOR MORE DETAILS SEE IN NOTION(OF THAT TUTORIAL NOTES DONW)
#-----------------------------------------------------------------------------------------------






