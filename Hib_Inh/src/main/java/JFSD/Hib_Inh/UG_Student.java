package JFSD.Hib_Inh;


import jakarta.persistence.Entity;

@Entity
public class UG_Student extends Student {
  
  String UG_StudentSpec;

  public String getUG_StudentSpec() {
    return UG_StudentSpec;
  }

  public void setUG_StudentSpec(String uG_StudentSpec) {
    UG_StudentSpec = uG_StudentSpec;
  }

}