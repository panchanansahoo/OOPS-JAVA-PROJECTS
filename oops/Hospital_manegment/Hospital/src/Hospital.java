
import java.util.ArrayList;

public class Hospital {

    ArrayList<Bed> beds = new ArrayList<Bed>();
    ArrayList<Doctor> doctors = new ArrayList<Doctor>();
    ArrayList<Patient> patients = new ArrayList<Patient>();
    int patientNo = 1;

    // DoctorAllocation[] allocation = new  DoctorAllocation[2000];
    public Hospital(int noOfBeds) {
        for (int i = 0; i < noOfBeds; i++) {
            beds.add(new Bed(i));
        }
    }

    public void addPatient(String Name, String BloodGroup, int Age, String Symtoms) {
        Patient newPatient = new Patient();
        newPatient.Name = Name;
        newPatient.BloodGroup = BloodGroup;
        newPatient.Age = Age;
        newPatient.Symtoms = Symtoms;

        for (int i = 0; i < this.beds.size(); i++) {
            if (beds.get(i).patient == null) {
                newPatient.NoOfBed = i + 1;
                newPatient.patientNo = patientNo;
                beds.get(i).patient = newPatient;
                
                patients.add(patientNo - 1, newPatient);
                patientNo++;
                break;
            }

        }
    }

    public void addDoctor(String Name, String Specialist, int Experience) {
        Doctor newDoctor = new Doctor();

        newDoctor.Name = Name;
        newDoctor.Specialist = Specialist;
        newDoctor.Experience = Experience;

        for (int i = 0; i < this.doctors.size(); i++) {
            if (doctors.get(i) == null) {
                newDoctor.DoctorId = i + 1;
                newDoctor.slot = 0;
                doctors.add(i, newDoctor);
                break;
            }

        }
    }

    public void Discharge(int patientNo) {
        for (int i = 0; i < this.beds.size(); i++) {
            if (beds.get(i).patient.patientNo == patientNo) {
                beds.remove(i);
                break;
            }
        }

    }

    // public void DoctorAllocation(int patientNo) {
    //     for (int i = 0; i < doctors.size(); i++) {
    //         if (doctors.get(i).slot < 5) {
    //             patients. = this.doctors[i].DoctorId;
    //             this.doctors[i].slot = +1;
    //             break;
    //         }

    //     }

    }

    public void ShowPatient() {
        for (int i = 0; i < this.beds.size(); i++) {
            if (this.beds.get(i).patient != null) {
                System.out.println("Active patient is: " + beds.get .patient.Name);
            }

        }
    }

    public void EmptyBeds() {
        for (int i = 0; i < this.beds.length; i++) {
            if (this.beds[i] == null) {
                System.out.println("Active patient is: " + this.beds[i].patient.Name);
            }

        }
    }

    public void showDoctors() {
        for (int i = 0; i < this.doctors.length; i++) {
            if (this.doctors[i] != null) {
                System.out.println("All Doctors are: " + this.doctors[i].Name);
            }
        }
    }

}
