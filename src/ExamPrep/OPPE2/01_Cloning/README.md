# Cloneable Interface

The Cloneable interface in Java is a marker interface that indicates a class supports object cloning. It works with the Object.clone() method to create a copy of an existing object instead of creating a new one manually.


```java

class myClass implements Cloneable{

    public myClass clone() throws CloneNotSupportedException{
        return (myClass)super.clone();
    }

}



```

