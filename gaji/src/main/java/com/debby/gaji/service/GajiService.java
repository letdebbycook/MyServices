package com.debby.gaji.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.debby.gaji.model.Gaji;
import com.debby.gaji.repository.GajiRepository;

@Service
public class GajiService {

     @Autowired
    private GajiRepository gajiRepository;

    public List<Gaji> getAllGaji() {
        return gajiRepository.findAll();
    }

    public Gaji getGajiById(Long id) {
        return gajiRepository.findById(id).orElse(null);
    }

    public Gaji createGaji(Gaji gaji) {

        double gajiPokok = 0;
        double tunjangan = 0;

        if (gaji.getGolongan().equalsIgnoreCase("3A")) {
            gajiPokok = 750000;
            tunjangan = 500000;
        } else if (gaji.getGolongan().equalsIgnoreCase("3B")) {
            gajiPokok = 900000;
            tunjangan = 600000;
        }

        double total = gajiPokok + tunjangan;
        double potongan = total * 0.02;
        double totalGaji = total - potongan;

        gaji.setGajiPokok(gajiPokok);
        gaji.setTunjangan(tunjangan);
        gaji.setJumlahGaji(totalGaji);

        return gajiRepository.save(gaji);
    }

    public void deleteGaji(Long id) {
        gajiRepository.deleteById(id);
    }
}
