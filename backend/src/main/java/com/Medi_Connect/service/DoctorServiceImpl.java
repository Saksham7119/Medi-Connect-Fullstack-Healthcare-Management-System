package com.Medi_Connect.service;

import com.Medi_Connect.dto.DoctorDTO;
import com.Medi_Connect.dto.DoctorProfileRequest;
import com.Medi_Connect.entity.Doctor;
import com.Medi_Connect.entity.User;
import com.Medi_Connect.repository.DoctorRepository;
import com.Medi_Connect.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;

@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public DoctorDTO getDoctorByUserId(Integer userId) {

        Doctor doctor = doctorRepository.findByUserUserId(userId);

        if (doctor == null) {
            return null;
        }

        return convertToDTO(doctor);
    }

    @Override
    public DoctorDTO configureDoctorProfile(Integer userId, DoctorProfileRequest request) {

        User user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            return null;
        }

        Doctor doctor = doctorRepository.findByUserUserId(userId);

        if (doctor == null) {
            doctor = new Doctor();
            doctor.setUser(user);
        }

        doctor.setAboutMe(request.getAboutMe());

        if (request.getPracticeStartDate() != null && !request.getPracticeStartDate().isEmpty()) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date startDate = sdf.parse(request.getPracticeStartDate());
                doctor.setPracticeStartDate(startDate);
            } catch (Exception e) {
                System.out.println("Could not parse practice start date: " + e.getMessage());
            }
        }

        Doctor savedDoctor = doctorRepository.save(doctor);

        return convertToDTO(savedDoctor);
    }

    @Override
    public boolean doctorProfileExists(Integer userId) {
        return doctorRepository.existsByUserUserId(userId);
    }

    private DoctorDTO convertToDTO(Doctor doctor) {
        DoctorDTO dto = new DoctorDTO();
        dto.setDoctorId(doctor.getDoctorId());
        dto.setAboutMe(doctor.getAboutMe());
        dto.setPracticeStartDate(doctor.getPracticeStartDate());
        dto.setUserId(doctor.getUser().getUserId());
        dto.setName(doctor.getUser().getName());
        dto.setEmail(doctor.getUser().getEmail());
        dto.setContact(doctor.getUser().getContact());
        return dto;
    }
}
