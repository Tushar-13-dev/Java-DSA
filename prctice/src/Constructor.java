 class Constructor {
    int RollNo;
    String Name;
    Constructor(){
        RollNo = 107;
        Name = "Tushar";

    }
     void display(){
         System.out.println("The Roll no Student is : " + RollNo);
         System.out.println("The Name of Student is : " + Name);
     }

     public static void main(String[] args) {
         Constructor c1 = new Constructor();
         c1.display();
     }

}

