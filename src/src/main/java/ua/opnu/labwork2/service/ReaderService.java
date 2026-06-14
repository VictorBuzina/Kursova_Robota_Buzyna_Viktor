package src.main.java.ua.opnu.labwork2.service;

import org.springframework.stereotype.Service;
import ua.opnu.labwork2.dto.ReaderCreateRequest;
import ua.opnu.labwork2.dto.ReaderResponse;
import ua.opnu.labwork2.entity.Reader;
import ua.opnu.labwork2.exception.DuplicateResourceException;
import ua.opnu.labwork2.exception.ResourceNotFoundException;
import ua.opnu.labwork2.repository.ReaderRepository;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReaderService {
    private final ReaderRepository readerRepository;
    public ReaderService(ReaderRepository readerRepository) { this.readerRepository = readerRepository; }

    public ReaderResponse createReader(ReaderCreateRequest request) {
        if (readerRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Reader with email " + request.email() + " already exists.");
        }
        Reader reader = new Reader();
        reader.setFirstName(request.firstName());
        reader.setLastName(request.lastName());
        reader.setEmail(request.email());
        reader.setPhone(request.phone());
        reader.setRegistrationDate(request.registrationDate());
        Reader saved = readerRepository.save(reader);
        return mapToResponse(saved);
    }

    public ReaderResponse getReaderById(Long id) {
        Reader reader = readerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Reader not found ID: " + id));
        return mapToResponse(reader);
    }

    public List<ReaderResponse> getAllReaders() {
        return readerRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public void deleteReader(Long id) {
        if (!readerRepository.existsById(id)) throw new ResourceNotFoundException("Reader not found ID: " + id);
        readerRepository.deleteById(id);
    }

    private ReaderResponse mapToResponse(Reader reader) {
        return new ReaderResponse(reader.getId(), reader.getFirstName(), reader.getLastName(), reader.getEmail(), reader.getPhone(), reader.getRegistrationDate());
    }
}