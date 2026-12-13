public class Course{
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName,String instructor, int size){
        if (courseName==null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name must not be empty.");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor must not be empty.");
        }
        if (size<=0) {
            throw new IllegalArgumentException("Course size must be positive, got: " + size);
        }
        this.courseName=courseName.trim();
        this.instructor=instructor.trim();
        this.students=new Student[size];
    }
    public String getCourseName() {
        return courseName;
    }
    public String getInstructor() {
        return instructor;
    }
    public int getCapacity() {
        return students.length;
    }
    public int getEnrolledCount(){
        int count =0;
        for (Student s: students) {
            if (s != null) {
                count++;
            }
        }
        return count;
    }
    public void addStudent(Student s, int index) {
        if (s==null) {
            throw new IllegalArgumentException("Student must not be null.");
        }
        if (index <0 || index >= students.length) {
            throw new IndexOutOfBoundsException(
                    "Index "+index+" is out of range (0-" + (students.length -1) + ").");
        }
        if (students[index]!=null) {
            throw new IllegalStateException("Slot " + index + "is already occupied.");
        }
        students[index]=s;
    }
    public double courseAverageGPA(){
        double sum =0.0;
        int count =0;
        for (Student s : students) {
            if (s != null){
                sum += s.getGPA();
                count++;
            }
        }
        return (count ==0)?0.0:sum/count;
    }
    public Student highestCreditStudent() {
        Student best=null;
        for (Student s:students) {
            if (s!=null && (best==null || s.getCredits()>best.getCredits())) {
                best=s;
            }
        }
        return best;
    }
    public String toString(){
        return String.format("Course{name='%s',instructor='%s', enrolled=%d/%d, averageGPA=%.2f}",
                courseName,instructor,getEnrolledCount(),students.length, courseAverageGPA());
    }
}