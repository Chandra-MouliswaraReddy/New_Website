package Encapsulation;

public class Student {
    private int rollNumber;
     private String name;
  private  boolean isAttended;


  public Student(int rollNumber)
  {
      this.rollNumber = rollNumber;
  }


  public void setStudentAttendance(boolean flag)
  {
      isAttended = flag;
      System.out.println("teacher assigned attendance to student");

  }

  public boolean getStudentAttendance()
  {
      System.out.println("Teacher acessed student attendance");
      return isAttended;
  }


}
