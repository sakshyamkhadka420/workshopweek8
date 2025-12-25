 

class Student{

    private int id;
    private String name;
    private String address;
    private long phoneNumber;
    private static String collegeName= "Harvard";

    public Student(int id, String name, String address, Long phoneNumber){
        this.id=id;
        this.name=name;
        this.address=address;
        this.phoneNumber=phoneNumber;
    }

    public void displayInfo(){
        System.out.println("ID:" + id);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("PhoneNum: " + phoneNumber);
    }
}
