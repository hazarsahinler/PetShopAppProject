package com.petshop.PetShopApp.service;

import com.petshop.PetShopApp.controller.ContactMessage;
import com.petshop.PetShopApp.repository.ContactMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContactMessageService {

    private final ContactMessageRepository contactMessageRepository;

    public ContactMessage saveMessage(ContactMessage message) {
        return contactMessageRepository.save(message);
    }

    public List<ContactMessage> findAllMessages() {
        return contactMessageRepository.findAll();
    }

    public void deleteMessageById(Long id) {
        contactMessageRepository.deleteById(id);
    }
    // ContactMessageService.java
 // import et
    // ...
    public long countMessages() {
        return contactMessageRepository.count();
    }

    public List<ContactMessage> findLatestMessages(int limit) {
        // En son eklenenleri (ID'ye göre tersten sıralı) ilk 'limit' kadarını getir.
        return contactMessageRepository.findAll(
                PageRequest.of(0, limit, Sort.by(Sort.Direction.DESC, "id"))
        ).getContent();
    }
}
