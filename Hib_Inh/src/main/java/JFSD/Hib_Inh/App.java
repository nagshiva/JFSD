package JFSD.Hib_Inh;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class App 
{
    public static void main( String[] args )
    {
       
    	 StandardServiceRegistry ssr= new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
         Metadata meta = new MetadataSources(ssr).getMetadataBuilder().build();  
          
         SessionFactory factory = meta.getSessionFactoryBuilder().build();
         Session session = factory.openSession();  
         Transaction t;
         
         Student p1=new Student();
         p1.Fn="Nagasiva";
         p1.Ln="ECE";
         session.save(p1);
         t= session.beginTransaction();
         t.commit();
         System.out.println("Student Record Created Sucessfully");
         
         UG_Student S2=new UG_Student();
         S2.Fn="Vignesh";
         S2.Ln="CSE";
         S2.UG_StudentSpec = "B.Tech";
         session.save(S2);
         t= session.beginTransaction();
         t.commit();
         System.out.println("UG Student Record Created Sucessfully");
         
         PG_Student S3=new PG_Student();
         S3.Fn="Mohan";
         S3.Ln="IT";
         S3.PG_StudentSpec = "M.Tech";
         session.save(S3);
         t= session.beginTransaction();
         t.commit();
         System.out.println("PG Student Record Created Sucessfully");
    }
}
