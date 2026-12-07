package com.medicare.medicine.service;

import com.medicare.medicine.entity.Medicine;
import com.medicare.medicine.repository.MedicineRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class MedicineService {

    private final MedicineRepository medicineRepository;

    public MedicineService(MedicineRepository medicineRepository) {
        this.medicineRepository = medicineRepository;
    }

    public Medicine createMedicine(Medicine medicine) {
        return medicineRepository.save(medicine);
    }

    public List<Medicine> getAllMedicines() {
        return medicineRepository.findAll();
    }

    public Medicine getMedicineById(Long id) {
        return medicineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medicine not found with id: " + id));
    }

    public Medicine updateMedicine(Long id, Medicine medicine) {
        Medicine existingMedicine = getMedicineById(id);
        existingMedicine.setName(medicine.getName());
        existingMedicine.setDescription(medicine.getDescription());
        existingMedicine.setPrice(medicine.getPrice());
        existingMedicine.setQuantity(medicine.getQuantity());
        return medicineRepository.save(existingMedicine);
    }

    public void deleteMedicine(Long id) {
        Medicine existingMedicine = getMedicineById(id);
        medicineRepository.delete(existingMedicine);
    }
}
