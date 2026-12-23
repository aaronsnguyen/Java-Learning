import java.awt.*;
import java.lang.reflect.Array;
import java.util.ArrayList;

/*  This program will use my patient class I made to store the patient
*   that I create in an Array that I can sort through and get patient information
* */

public class Main {

    //Method for searching for a patient by ID and return the matching patient
    private static String findPatientById(Patient[] patientList, int patientId) {
        for (Patient patient: patientList) {
            if (patient.getPatientID() == patientId) {
                return patient.displayInformation();
            }
        }
        return "patient can not be found";
    }


    public static void main(String[] args) {
        //Created 3 objects
        Patient patient1 = new Patient("Aaron", 26, 1);
        Patient patient2 = new Patient("Bob", 10, 2);
        Patient patient3 = new Patient("Ren", 40, 3);

        //Add object into Array
        Patient[] patientList = {patient1, patient2, patient3};

        //Traverse through array and print out patient information
        for (Patient patient : patientList) {
            System.out.println(patient.displayInformation());
        }

        //testing the findPatientByID method
        System.out.println(findPatientById(patientList, 0));
        System.out.println(findPatientById(patientList, 3));
    }

}


