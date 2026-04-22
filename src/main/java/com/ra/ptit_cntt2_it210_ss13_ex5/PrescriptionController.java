package com.ra.ptit_cntt2_it210_ss13_ex5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    @GetMapping
    public String list(@RequestParam(required = false) String patientId, Model model) {
        List<Prescription> list;
        if (patientId != null && !patientId.isEmpty()) {
            list = prescriptionRepository.searchByPatient(patientId);
        } else {
            list = prescriptionRepository.findAll();
        }
        model.addAttribute("prescriptions", list);

        return "list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("prescription", new Prescription());
        return "add";
    }

    @PostMapping("/add")
    public String save(@ModelAttribute Prescription prescription, Model model) {
        for (PrescriptionDetail detail : prescription.getDetails()) {
            if (detail.getQuantity() != null && detail.getQuantity() < 0) {
                model.addAttribute("error", "Số lượng thuốc không được âm!");
                return "add";
            }
            detail.setPrescription(prescription);
        }
        prescriptionRepository.save(prescription);
        return "redirect:/prescriptions";
    }
}