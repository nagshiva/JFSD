package JFSD.Hib_Inh;


import jakarta.persistence.Entity;

@Entity
public class PG_Student extends Student {
  
  String PG_StudentSpec;

  public String getPG_StudentSpec() {
    return PG_StudentSpec;
  }

  public void setPG_StudentSpec(String pG_StudentSpec) {
    PG_StudentSpec = pG_StudentSpec;
  }

}