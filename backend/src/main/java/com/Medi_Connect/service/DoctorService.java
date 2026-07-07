package com.Medi_Connect.service;

import com.Medi_Connect.dto.DoctorDTO;
import com.Medi_Connect.dto.DoctorProfileRequest;

public interface DoctorService {

    DoctorDTO getDoctorByUserId(Integer userId);

    DoctorDTO configureDoctorProfile(Integer userId, DoctorProfileRequest request);

    boolean doctorProfileExists(Integer userId);
}
