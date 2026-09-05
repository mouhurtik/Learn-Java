# **03 Exception Handling**

## Exception Handling is the Procedure to Keep the program continue running even if some Error
## has occured.

## We do this by the following Blocks in the program.

## 1.We run the function which can cause Error in the Blocks

```java
try{
    // We pass on a function here which could throw and error possibly
}

catch (ArithmeticException e){
    // We can use a catch block for Specific Exceptions.
}

catch (Exception e){
    // We Can Create Multiple catch blocks and a full Exception Block to catch all types
    // of exceptions.
}

finally{
    // Will Be Executed After The Above 2 Blocks regardless of the errors.
}
```

2.Exception Class- A problem here is that not every exception is inbuilt in Java,
Hence we have to 

```java
class myException extends Exception{ // Create a Name exception class that extends Exception

    public String toString(){ // Create own toString Method.
        return "My Error Message";
    }
    
    
    //public myException(String message){
        //super(message);
    //} This default constructor is mostly not required since it is already given most places.
}

class myClass{
    public void myFunction throws myException{
        throw new myException(); // Throw a new instance of the Exception when needed.

    }
} 


```

Resources: https://java-oppe2.vercel.app/#exception-handling


Place problems and solutions in `problems/`.