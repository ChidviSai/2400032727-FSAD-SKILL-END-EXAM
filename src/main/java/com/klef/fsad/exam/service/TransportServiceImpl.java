package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;

@Service
public class TransportServiceImpl implements TransportService {

    @Autowired
    private TransportRepository transportRepository;

    @Override
    public Transport addTransport(Transport transport) {
        return transportRepository.save(transport);
    }

    @Override
    public String deleteTransportById(int id) {
        if (transportRepository.existsById(id)) {
            transportRepository.deleteById(id);
            return "Transport Deleted Successfully";
        } else {
            return "Transport ID Not Found";
        }
    }
}