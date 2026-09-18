DOCUMENTATION LINK: https://docs.spring.io/spring-ai/reference/api/chat-memory.html


Till Now:

INTERFACE        DEFAULT IMPLEMENTATION CLASS           WORK

ChatMemory(I) -> MessageWindowChatMemory(C) =>chat Memory defines & manages what to store,time,tokens limit etc
ChatMemoryRepository(I)->InMemoryChatMemoryRepository(C)=>CMR is actually used to store the data/chat/messages
InMemoryChatMemoryChatMemoryRepository(C) =>uses InMemory (Concurrent HashMap) to store the data

These are the default implementation classes of these interface,we can change the implementation based on our requirement either to OTHER 1)BUILTIN 2)CUSTOM implemenatations

    
But for large applications we should NOT use this InMemory ,we should use DATABASE

AIM:
using BUILTIN CMR implemenation class ie JDBC CRM Impl class  as CRM for our application, so we can store the data/chat/messages using JDBC into our sql/relational databases

[CRM: chat memory repository]

NOTE:
1. BUILTIN CRM : already their implementations are provided by SPRING AI by autoconfiguration,we need NOT to implement that class.
                 we just need to use that Built In CRM into our application as CRM
                [SPRING AI DEFUALT PROVIDES IMPLEMENTATION WE NEED TO USE IT ONLY OUR APPLICAITON]
2. DEFAULT CRM: if no BuilIn CRM is used, but the ChatMemory(I) is Autowired/its bean is required,sprin ai doesnot know to get which implemenatiation class know 
                so we have @Primary for implemenation classes(so that if any qualifier for that implemenataion class is used ,defaultly that implemenation bean is autowired)
   [SPRING AI DEFUALT PROVIDES IMPLEMENTATION iF NO QUALIFER IMPLEMENTATION CLASS IS SPECIFIED ,THEN THIS IMPLEMENTION CLASS IS USED]

3.CUSTOM CRM : CUSTOM IMPLEMENTATION CLASS(default INMEMORY impl,now instead of this Inmemory we want to use some custom changes/custom impl a/c ot our choice) OF CHAT MEMORY
                [WE SHOULD DEFINE OUR OWN IMPLENTATION FOR THAT INTERFACE ,SPRING AI DOES NOT PROVIDE DEFAULT IMPLEMENTAION]


ie, MessageWindowChatMemory(to control what to store)=> uses JDBCchatMemory(to store the data/chat/messages) => store in database

only changes : InMemoryChatMemoryRepository(C) -> JDBCchatMemory
                InMemory                      -> database



#----------------------------------------------------------------------------------
Steps:

1.Follow a/c to the dodumentations
2.configure that dependency from documenation/mvn central repository => and Reload the maven project
3.throught that depencdency spring ai does autoconfiguration =>and creates the bean of that JdbcChatMemoryRepository
4.so we can use that bean [object contains methods and thier implementations of CMR(I)],so we can use that methods,impelemntations  and store that data into database
5.search (Ctrl+N and search for class name ie JdbcChatMemoryRepository) class ,understand the code of that class(understand what each line does,and navigination to their innner classes(by ctrl+Click) on that class name and navigating to that class,ex:JDBC Tempate)


6.Supported database/dialect abstraction for that depencdency is given in docs
7.since we want to use SQL as a database to store the data/chat/messages => we should use the SQL database dependency connnecter j (from mvn repository, helps us to configure the sql and spring relationship)
8. now we should configure our database (like its location in our local host laptop)

Documentation link (for spingboot with sql database ):https://docs.spring.io/spring-boot/reference/data/sql.html

9.Copy the application.properties for it, username:root password:kavyadevi@502 
10.create a database/give the existed database name instead of given datbase name
11.In that database only table is created and store the chat/messages

12.Jdbc use this configuration,dependency and establisihes the connection wiht that database

13.JdbcChatMemoryRepository bean is autoconfiguured(created) by spring ai thourhg dependency
14.to mange this CMR we need ChatMemory(C) related to that JdbcCRM instead of default (inmemory =>Message window chatMemory)

15.so we should create a ChatMemory Bean ,that is used to manage the JdbcCMR ,so we should create
     ChatMemory bean ,using the MessagwwindoChatMemory class 
code is in docs

NOTE: we should configure the ChatMemoryAdvisor[this only brings the related previous data store in database,and add as context for the query sent to the ai model ] & and use it with  chatClient builder 
,so that only it will funciton

-------------------------------------------------------------------------

16.Now if ask question ,ai return rsponses ,these message(user/asssistant )are stored in database (in table)

NOTE: Configuration is differnt but process is same as InMemory
=>Messages are stored as  ConverstaionId => Messages
=>concersationId is created automatically
=>so even though we ask any question on that ,since same Conve..Id ,so we get the RESPONSE (hence data is stored)
=>only prev 10(or given no of)messages are added to prompt

17. defautl table name & database schema is prvoided by default
18. to change the schema
    
    ->resouces/schema folder create
    ->create a file in it,and write the schema
    ->to spring ai with sql database ,,and we have an application.properties to define schema of that database
    spring.ai.....schema= path of the schmea where it is located

NOTE: max messages increse ayya koddi ,more context is added to prompt and tokens consume more

Max_messaages  increses =>  token increase
Max_messages decreases => token decrease


# conversation_id, content, type, timestamp, sequence_id
user-1, My name is kavya, USER, 2026-09-18 15:25:20, 0
'user-1', 'Hello Kavya! Nice to meet you. How can I help you today?', 'ASSISTANT', '2026-09-18 15:27:02', '1'
'user-1', 'what is my name', 'USER', '2026-09-18 15:28:56', '2'
