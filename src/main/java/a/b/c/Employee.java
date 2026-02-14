package a.b.c;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("e1")
public class Employee {
    @Value("1")
    private int empid;
    @Value("Ishan")
    private String name;
    @Value("Bihar")
    private String city;

    public void setEmpId(int empid){
        this.empid=empid;
    }
    public int getEmpId(){
        return empid;
    }

    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }

    public void setCity(String city){
        this.city=city;
    }
    public String getCity(){
        return city;
    }

    public String toString(){
        return "Employee [empid="+empid+",name="+name+",city="+city+"]";
    }

}
