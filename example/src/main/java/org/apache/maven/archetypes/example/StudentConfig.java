package org.apache.maven.archetypes.example;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@configuration
public class StudentConfig {
@Bean(name="st1")
public Student getStudent() {
	Student s=new Student();
	s.setS_id(101);
	s.setSname("Arun");
	s.setMarks(100);
	 return s;
	}
@Bean(name = "col1")
public College getCollege() {
    College c = new College();
    c.setC_id(1);
    c.setcName("ABC College");
    c.setStudent(getStudent());

    return c;
}
}
