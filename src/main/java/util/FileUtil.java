package util;

import storage.DoctorStorage;
import storage.PatientStorage;
import storage.UserStorage;

import java.io.*;

public class FileUtil {
    private static final String DOCTOR_DATA_FILE = "C:\\Users\\Admin\\IdeaProjects\\MedicalCentre-maven\\src\\main\\java\\data\\doctorData.data";
    private static final String PATIENT_DATA_FILE = "C:\\Users\\Admin\\IdeaProjects\\MedicalCentre-maven\\src\\main\\java\\data\\patientData.data";
    private static final String USER_DATA_FILE = "C:\\Users\\Admin\\IdeaProjects\\MedicalCentre-maven\\src\\main\\java\\data\\userData.data";

    public static void serializeDoctorData(DoctorStorage doctorStorage){
        try(ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(DOCTOR_DATA_FILE))){
            outputStream.writeObject(doctorStorage);
        } catch (FileNotFoundException e) {
            System.out.println("File not found for doctor data" + e);
        } catch (IOException e) {
            System.out.println("Failed to serialize doctor data" + e);
        }
    }

    public static void serializePatientData(PatientStorage patientStorage){
        try(ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(PATIENT_DATA_FILE))){
            outputStream.writeObject(patientStorage);
        } catch (FileNotFoundException e) {
            System.out.println("File not found for patient data" + e);
        } catch (IOException e) {
            System.out.println("Failed to serialize patient data" + e);
        }
    }


    public static void serializeUserData(UserStorage userStorage){
        try(ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(USER_DATA_FILE))){
            outputStream.writeObject(userStorage);
        } catch (FileNotFoundException e) {
            System.out.println("File not found for user data" + e);
        } catch (IOException e) {
            System.out.println("Failed to serialize user data" + e);
        }
    }

    public static DoctorStorage deseralizeDoctorStorage(){
        try(ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(DOCTOR_DATA_FILE))){
            Object obj = objectInputStream.readObject();
            if(obj instanceof DoctorStorage doctorStorage){
                return doctorStorage;
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found for doctor data" + e);
        } catch (IOException e) {
            System.out.println("Failed to serialize doctor data" + e);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return new DoctorStorage();
    }

    public static PatientStorage deseralizePatientStorage(){
        try(ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(PATIENT_DATA_FILE))){
            Object obj = objectInputStream.readObject();
            if(obj instanceof PatientStorage patientStorage){
                return patientStorage;
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found for patient data" + e);
        } catch (IOException e) {
            System.out.println("Failed to serialize patient data" + e);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return new PatientStorage();
    }

    public static UserStorage deseralizeUserStorage(){
        try(ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(USER_DATA_FILE))){
            Object obj = objectInputStream.readObject();
            if(obj instanceof UserStorage userStorage){
                return userStorage;
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found for user data" + e);
        } catch (IOException e) {
            System.out.println("Failed to serialize user data" + e);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return new UserStorage();
    }

}
