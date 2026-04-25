package com.management.doctor_management.repository;

import com.management.doctor_management.model.Doctor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class DoctorRepository {

    // static List — dữ liệu được chia sẻ giữa tất cả request, không bị reset
    private static final List<Doctor> doctors = new ArrayList<>();

    static {
        doctors.add(new Doctor(
                1,
                "BS. Nguyễn Văn An",
                "Tim mạch",
                15,
                "0901234567",
                "Bệnh viện Bạch Mai, Hà Nội",
                "doctor1.jpg"
        ));
        doctors.add(new Doctor(
                2,
                "BS. Trần Thị Bình",
                "Nhi khoa",
                10,
                "0912345678",
                "Bệnh viện Nhi Đồng 1, TP.HCM",
                "doctor2.jpg"
        ));
        doctors.add(new Doctor(
                3,
                "BS. Lê Minh Cường",
                "Thần kinh",
                20,
                "0923456789",
                "Bệnh viện Việt Đức, Hà Nội",
                "doctor3.jpg"
        ));
        doctors.add(new Doctor(
                4,
                "BS. Phạm Thị Dung",
                "Da liễu",
                8,
                "0934567890",
                "Bệnh viện Da liễu TP.HCM",
                "doctor4.jpg"
        ));
        doctors.add(new Doctor(
                5,
                "BS. Hoàng Văn Emm",
                "Chấn thương chỉnh hình",
                12,
                "0945678901",
                "Bệnh viện 108, Hà Nội",
                "doctor5.jpg"
        ));
    }

    public List<Doctor> findAll() {
        return new ArrayList<>(doctors);
    }

    public Doctor findById(int id) {
        return doctors.stream()
                .filter(d -> d.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
