package storage;
import exception.DoctorNotFoundException;
import model.Doctor;
import model.Profession;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


public class DoctorStorage implements Serializable {
    private List<Doctor> doctors = new ArrayList<>();

    public void add(Doctor doctor) {
        doctors.add(doctor);
    }

    public void searchDoctorByProfession(Profession profession) {
        boolean found = false;
        for (Doctor doctor : doctors) {
            if (doctor.getProfession() == profession) {
                System.out.println(doctor);
                found = true;
            }
        }
        if (!found) {
            System.out.println("There is " + profession + " no such profession");
        }
    }

    public void deleteDoctorById(String id) {

        Boolean found = false;
        for (Doctor doctor :doctors) {
            if (doctor.getId().equals(id)) {
                doctors.remove(doctor);
                System.out.println("Doctor's has been successfully deleted!");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("There is no doctor with this ID");

        }
    }

    public void print(){
        for (Doctor doctor : doctors) {
            System.out.println(doctor);
        }
    }
    public Doctor getByid(String id) throws DoctorNotFoundException{
        for(Doctor doctor : doctors) {
            if(doctor.getId().equals(id)){
                return doctor;
            }
        }
        throw new DoctorNotFoundException("Doctor with " + id + " does not exists!");
    }

    public Doctor getDoctorByPhoneNumber(String phoneNumber) throws DoctorNotFoundException {
        for (Doctor doctor : doctors) {
            if (doctor.getPhoneNumber().equals(phoneNumber)){
                return doctor;
            }
        }
        throw new DoctorNotFoundException("There is no doctor with this phonenumber " + phoneNumber);
    }



}
