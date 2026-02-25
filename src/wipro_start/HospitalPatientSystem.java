package wipro_start;
import java.util.*;
class Patient{
	private int id;
	private String name;
	Patient(int id,String name){
		this.id=id;
		this.name=name;
		
	}
	public int getid() {
		return id;
	}
@Override
public boolean equals(Object obj) {
	if(this==obj) return true;
	if(!(obj instanceof Patient)) return false;
	Patient other = (Patient) obj;
	return this.id==other.id;
}
@Override
public int hashCode() {
	return Integer.hashCode(id);
}
@Override
public String toString() {
	return "Patient ID: " + id + "Name: "+name;
}
}
class HospitalSystem{
	private Set<Patient> patients= new HashSet<>();
	public void RegisterPatient(Patient patient) {
		if(patients.contains(patient)) {
			System.out.println("this patient already exists");
		}
		else {
			System.out.println("patient has been successfully registered");
			patients.add(patient);
		}
	}
	public void ViewPatients(){
		System.out.println("Registered Patients: ");
		for(Patient x:patients) {
			System.out.println(x);
		}
	}
}
public class HospitalPatientSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HospitalSystem hospital=new HospitalSystem();
		Patient p1=new Patient(101,"harthik");
		Patient p2=new Patient(102,"jaswith");
		Patient p3=new Patient(103,"harthik");
		
		hospital.RegisterPatient(p1);
		hospital.RegisterPatient(p2);
		hospital.RegisterPatient(p3);
		
		hospital.ViewPatients();
		
	}

}
