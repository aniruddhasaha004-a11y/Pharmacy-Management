package com.pharmacy.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MedicineService {

    @Autowired
    private MedicineRepository medicineRepository;

    public List<Medicine> getAllMedicines() {
        return medicineRepository.findAll();
    }

    public Medicine getMedicineById(Long id) {
        return medicineRepository.findById(id).orElse(null);
    }

    public Medicine addMedicine(Medicine medicine) {
        return medicineRepository.save(medicine);
    }

    public Medicine updateMedicine(Long id, Medicine details) {
        Medicine medicine = medicineRepository.findById(id).orElse(null);
        if (medicine != null) {
            medicine.setName(details.getName());
            medicine.setCategory(details.getCategory());
            medicine.setPrice(details.getPrice());
            medicine.setStock(details.getStock());
            medicine.setManufacturer(details.getManufacturer());
            medicine.setDescription(details.getDescription());
            return medicineRepository.save(medicine);
        }
        return null;
    }

    public void deleteMedicine(Long id) {
        medicineRepository.deleteById(id);
    }

    public List<Medicine> searchMedicines(String name) {
        return medicineRepository.findByNameContaining(name);
    }

    public List<Medicine> getMedicinesByCategory(String category) {
        return medicineRepository.findByCategory(category);
    }
}