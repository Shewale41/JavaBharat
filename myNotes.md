
1. Checked and unchecked exception 
    - checked exception are those which are encountered at compiletime so java tell you to handle them before compilation. so  we have to handle the checked exceptions otherwise code wont compile . ex FileNotFoundException
    - unchecked expection doesnt throw error even if you dont handle or do something about it like nullPointer and other runtimeException but it is a good practice to handle those okay 
   - Any expception which is not Runtime Exception is a checked exception

2. try catch finally 
   - suppose we have a finally then finally will always work or run no matter what so in a case where there is a return in try block and return in finally block so it can overide the try's return and will return the finally's return its so cool 
  - finally is mostly used to clean things like we did  to release resources in postgresql
    
3. Exception stackTrace and e.getMessage 
  - we can get the stackTrace i.e the method that called this exception like with e.printStackTrace and for e.getMessage we get the error message 
    
4. Error and exception are both comes under the Throwable class
   
5. Custom Exceptions
  - for custom exceptions we have to extend the RuntimeException class and call the construtor to send the message 
    
6. Rest APi call path 
   Client -> Http Request -> Controller -> 
   Service -> Repository -> Database 

7. Spring and Springboot 
   - spring is an java framework provides security , web infrastructure , data access
   - Springboot built on springboot to provide auto configuration and reduces many manual tasks 

8. Java Generic
  - Java genric classes That accepts generic object type <T> A class with this Type can take any type of Object at the time of declaration 
  - Note it can only take objects and primitive types like int , char okay can take Integer , Character 

