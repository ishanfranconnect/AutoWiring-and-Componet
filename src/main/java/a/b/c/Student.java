package a.b.c;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Student {
    private String name;
    @Autowired
    @Qualifier("address2")
    // jab aap Autowired annotation likhte ho toh set method call karta h 
    private Address address;

    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }

    // @Autowired
    public void setAddress(Address address){
        this.address=address;
    }
    public Address getAddress(){
        return address;
    }
    public Student(){
        super();
    }
    
    public Student(String name,Address address){
        super();
        this.name=name;
        this.address=address;
        System.out.println("i am in constructor");
    }
    @Override
    public String toString(){
        return "Student [name="+name+",address="+address+"]";
    }
    public void init(){
        System.out.println(" I am in init method");
    }
    public void destroy(){
        System.out.println("I am in destroy method");
    }
}
