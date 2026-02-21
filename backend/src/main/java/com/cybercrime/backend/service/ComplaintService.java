package com.cybercrime.backend.service;

import com.cybercrime.backend.dto.ComplaintRequest;
import com.cybercrime.backend.dto.ComplaintResponse;
import com.cybercrime.backend.entity.Complaint;
import com.cybercrime.backend.entity.User;
import com.cybercrime.backend.repository.ComplaintRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ComplaintService {

    private final ComplaintRepository complaintRepository;
    private final UserService userService;

    public ComplaintService(ComplaintRepository complaintRepository, UserService userService) {
        this.complaintRepository = complaintRepository;
        this.userService = userService;
    }

    public ComplaintResponse addComplaint(ComplaintRequest request) {
        User user = userService.getUserById(request.getUserId());

        Complaint complaint = Complaint.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .crimeType(request.getCrimeType())
                .status("PENDING")
                .date(LocalDateTime.now())
                .user(user)
                .build();

        return toResponse(complaintRepository.save(complaint));
    }

    public List<ComplaintResponse> getMyComplaints(Long userId) {
        userService.getUserById(userId);
        return complaintRepository.findByUserId(userId).stream()
                .map(this::toResponse)
                .toList();
    }

    public List<ComplaintResponse> getAllComplaints() {
        return complaintRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public ComplaintResponse updateStatus(Long complaintId, String status) {
        Complaint complaint = complaintRepository.findById(complaintId)
                .orElseThrow(() -> new IllegalArgumentException("Complaint not found"));

        complaint.setStatus(status.toUpperCase());
        return toResponse(complaintRepository.save(complaint));
    }

    private ComplaintResponse toResponse(Complaint complaint) {
        return ComplaintResponse.builder()
                .id(complaint.getId())
                .title(complaint.getTitle())
                .description(complaint.getDescription())
                .crimeType(complaint.getCrimeType())
                .status(complaint.getStatus())
                .date(complaint.getDate())
                .userId(complaint.getUser().getId())
                .build();
    }
}