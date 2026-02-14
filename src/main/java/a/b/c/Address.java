package a.b.c;

public class Address {
    private String city,state,country;
    public void setCity(String city){
        this.city=city;
    }
    public String getCity(){
        return city;
    }
    public void setState(String state){
        this.state=state;
    }
    public String getState(){
        return state;
    }
    public void setCountry(String country){
        this.country=country;
    }
    public String getCountry(){
        return country;
    }

    public Address(String city,String state,String country){
        this.city=city;
        this.state=state;
        this.country=country;
    }
    public Address(){
        super();
    }
    public String toString(){
        return "Address [city="+city+",state="+state+",country="+country+"]";
    }

}
