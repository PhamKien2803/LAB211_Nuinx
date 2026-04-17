package controller;

import model.Doctor;
import utils.ValidateDoctor;
import view.DoctorInput;

import java.util.ArrayList;

public class ManageDoctor {

    private final ValidateDoctor check = new ValidateDoctor();
    private final ArrayList<Doctor> list = new ArrayList<>();

    public boolean addDoctor() throws Exception {
        Doctor doctor = DoctorInput.inputNewDoctor();

        if (doctor == null) {
            throw new Exception("Data does not exist");
        }

        if (check.checkDuplicateCode(list, doctor.getCode())) {
            throw new Exception("Doctor code [" + doctor.getCode() + "] is duplicate");
        }

        list.add(doctor);
        System.out.println("Add doctor successful!");
        return true;
    }

    public boolean updateDoctor() throws Exception {
        if (list.isEmpty()) {
            throw new Exception("Doctor list is empty");
        }

        String code = DoctorInput.inputCode("Enter code to update: ");

        Doctor old = getDoctorByCode(code);
        if (old == null) {
            throw new Exception("Doctor code doesn’t exist");
        }

        Doctor newData = DoctorInput.inputUpdateDoctor();

        if (newData.getName() != null)
            old.setName(newData.getName());
        if (newData.getSpecialization() != null)
            old.setSpecialization(newData.getSpecialization());
        if (newData.getAvailability() >= 0)
            old.setAvailability(newData.getAvailability());

        System.out.println("Update doctor successful!");
        return true;
    }

    public boolean deleteDoctor() throws Exception {
        if (list.isEmpty()) {
            throw new Exception("Doctor list is empty");
        }

        String code = DoctorInput.inputCode("Enter code to delete: ");
        Doctor d = getDoctorByCode(code);
        if (d == null) {
            throw new Exception("Doctor code not found");
        }

        list.remove(d);
        System.out.println("Delete doctor successful!");
        return true;
    }

    public void searchDoctor() {
        String text = DoctorInput.inputSearchText();
        ArrayList<Doctor> result = new ArrayList<>();
        for (Doctor d : list) {
            if (d.getCode().toLowerCase().contains(text.toLowerCase())
                    || d.getName().toLowerCase().contains(text.toLowerCase())
                    || d.getSpecialization().toLowerCase().contains(text.toLowerCase())) {
                result.add(d);
            }
        }

        System.out.println("--------- Result ---------");
        if (result.isEmpty()) {
            System.out.println("No doctor found.");
        } else {
            displayDoctors(result);
        }
    }

    public Doctor getDoctorByCode(String code) {
        for (Doctor d : list) {
            if (d.getCode().equalsIgnoreCase(code)) {
                return d;
            }
        }
        return null;
    }

    public ArrayList<Doctor> getAll() {
        return list;
    }

    public boolean isDoctorExist(String code) {
        return getDoctorByCode(code) != null;
    }

    public void displayDoctors(ArrayList<Doctor> list) {
        if (list.isEmpty()) {
            System.out.println("List is empty.");
            return;
        }
        System.out.printf("%-10s%-25s%-25s%-15s\n",
                "Code", "Name", "Specialization", "Availability");

        for (Doctor d : list) {
            System.out.printf("%-10s%-25s%-25s%-15d\n",
                    d.getCode(),
                    d.getName(),
                    d.getSpecialization(),
                    d.getAvailability());
        }
    }
}
