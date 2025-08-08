package JFSD.Hib_Inh;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Student {
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  int id;
    String Fn,Ln;
    public int getId() {
      return id;
    }
    public void getId(int id) {
      this.id = id; 
    }
    public String getFn() {
      return Fn;
    }
    public void getFN(String fn) {
      Fn=fn;
    }
    public String getLn() {
      return Ln;
    }
    public void getLn(String ln) {
      Ln=ln;
    }
  }

