import javax.xml.namespace.QName;

public class Student {

        String name;
         double psp;
         String batch;
         String email;
         double rollNum;

         // making private because user cant use it
    private Student(StudentBuilder data) {
        //validations
        if (data.getEmail() == null) {
            throw new RuntimeException("email should compulsory be set");
        }
        this.name = data.getName();
        this.psp = data.getPsp();
        this.batch = data.getBatch();
        this.email = data.getEmail();
        this.rollNum = data.getRollNum();

    }

   public static StudentBuilder  getBuilder(){

        return new StudentBuilder();
   }

    public static class StudentBuilder {

        String name;
        double psp;
        String batch;
        String email;
        double rollNum;

        // making private so that user can use this
        private StudentBuilder(){

        }

        public StudentBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public StudentBuilder setPsp(double psp) {
            this.psp = psp;
            return this;
        }

        public StudentBuilder setBatch(String batch) {
            this.batch = batch;
            return this;
        }


        public StudentBuilder setEmail(String email) {
            this.email = email;
            return this;
        }

        public StudentBuilder setRollNum(double rollNum) {
            this.rollNum = rollNum;
            return this;
        }

        public String getName() {
            return name;
        }

        public double getPsp() {
            return psp;
        }

        public String getBatch() {
            return batch;
        }

        public String getEmail() {
            return email;
        }

        public double getRollNum() {
            return rollNum;
        }
        public Student build(){
            return new Student(this);
        }

    }
}
