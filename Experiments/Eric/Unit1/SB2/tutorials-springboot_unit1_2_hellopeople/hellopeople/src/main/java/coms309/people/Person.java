package coms309.people;




public class Person {

    private String userName;

    private String memberType;

    private String address;

    private String telephone;

    public Person(){
        
    }

    public Person(String userName, String memberType, String address, String telephone){
        this.userName = userName;
        this.memberType = memberType;
        this.address = address;
        this.telephone = telephone;
    }

    public String getuserName() {
        return this.userName;
    }

    public void setuserName(String userName) {
        this.userName = userName;
    }

    public String getmemberType() {
        return this.memberType;
    }

    public void setmemberType(String memberType) {
        this.memberType = memberType;
    }

    public String getAddress() {
        return this.address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getTelephone() {
        return this.telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    @Override
    public String toString() {
        return userName + " "
               + memberType + " "
               + address + " "
               + telephone;
    }
}
