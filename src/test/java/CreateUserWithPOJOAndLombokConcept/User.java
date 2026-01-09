package CreateUserWithPOJOAndLombokConcept;
//POJO Class
public class User {

    //need to maintain 4 variables here
    private String name;
    private String email;
    private String gender;
    private String status;

    //constructor name same as class name
    public User() {};
    //parameterized constructor
    public User(String name, String email, String gender, String status) {
        this.name = name;//this is reference variable, local variable
        this.email = email;
        this.gender = gender;
        this.status = status;
    }
    //generating getters and setters by right click and generate
    public String getName() {
        return name;
    }
    //purpose of setter is to set the value of the variable
    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
//right click and generate toString method-- to represent the object in string format
    @Override //represents object ref, method coming from object class
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", gender='" + gender + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
//    User u = new User();
//    print(u);//prints memory reference
}

//java object(POJO) - plain old java object
//when you convert this POJO into any other format(json/xml/other) -- then it is serialization(marshalling)
//when you convert this format or any other format into POJO -- then it is deserialization(unmarshalling)
//in post call -- request body is in json form


//post--- request body is in json form
//POJO ----> json(serialization)
//response is in json form ----> POJO
//then convert json -->  pojo (deserialization)


//get call ---> no body in request body --- No Serialization required
//response is in json form ----> POJO
//then convert json to pojo ----> deserialization

//put and patch call --> body in request body -- serialization
//response is in json form ----> POJO -- deserialization


//POJO- Plain old java object
//fields/vars--all fields shall be private variables
//methods --getters and setters shall be present - public --encapsulation concept
//constructors--default/parameterized constructor shall be present
//can not have any parent class/interface
//can not have any business logic
//only data carrier
//no annotations @
//can override the methods from Object class:
//parent class in java is object class
