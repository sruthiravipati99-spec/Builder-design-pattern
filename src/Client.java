public class Client {

    public static void main(String[] args) {

       Student.StudentBuilder sb = Student.getBuilder();

        Student  s=  sb.setName("Akash")
                .setPsp(78.0)
                .setBatch("morng")
                .setEmail("Akash159@gmail.com")
                .setRollNum(125)
                .build();
        System.out.println("debug");
     }
}
