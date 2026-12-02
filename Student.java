public class Student {
    private int id;
    private static int iD = 0;
    private String firstName;
    private String lastName;
    private int gradYear;
    private Course course1;
    private Course course2;
    private Course course3; 
    private Course course4;
    private Course course5;

    public Student (String firstName, String lastName, int gradYear, Course course1, Course course2, Course course3, Course course4, Course course5){
        this.firstName = firstName;
        this.lastName = lastName;
        this.gradYear = gradYear;
        this.course1 = course1;
        this.course2 = course2;
        this.course3 = course3;
        this.course4 = course4;
        this.course5 = course5;

        id = iD;
        iD++;
    }

    public boolean isEnrolledIn(Course name){
        if (course1.equals(name) || (course2.equals(name)) || (course3.equals(name)) || (course4.equals(name)) || (course5.equals(name))){ //need course name not "toString"
            return true;
        } else {
            return false;
        }
    }

    public static boolean takesSubject(Student kid, String subject){
        String label = kid.course1.getSubject();
        String label2 = kid.course2.getSubject();
        String label3 = kid.course3.getSubject();
        String label4 = kid.course4.getSubject();
        String label5 = kid.course5.getSubject();
        
        if (label.equals(subject) || label2.equals(subject) || label3.equals(subject) || label4.equals(subject) || label5.equals(subject)){
            return true;
        } else {
            return false;
        }
    }

    public String toString(){
        return id + " - " + firstName + " " + lastName + " (Class of " + gradYear + ") \n1. " + course1 + "\n2. " + course2 + "\n3. " + course3 + "\n4. " + course4 + "\n5. " + course5 + "\n";
    }
}
