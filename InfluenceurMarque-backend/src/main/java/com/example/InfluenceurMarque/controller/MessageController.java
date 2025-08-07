package com.example.InfluenceurMarque.controller;

import com.example.InfluenceurMarque.dto.MessageDto;
import com.example.InfluenceurMarque.entity.UserProfile;
import com.example.InfluenceurMarque.repository.UserProfileRepository;
import com.example.InfluenceurMarque.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/message")
@CrossOrigin(value = "http://localhost:4200", allowCredentials = "true")
public class MessageController {
    @Autowired
    private MessageService messageService;

    @Autowired
    private UserProfileRepository userProfileRepository;
    @GetMapping("/allMessages")
    public List<MessageDto> allMessages() throws Exception {
        return messageService.getAll();
    }

    @GetMapping("/showMessage")
    public MessageDto getMessage(Long id) throws Exception {
        return messageService.get(id);
    }

    @PostMapping("/addMessage")
    public void save(@RequestBody MessageDto messageDto) throws Exception {
        messageDto.setSentAt(LocalDateTime.now());
        messageService.add(messageDto);
    }

    @PostMapping("/addMessages")
    public void addMessageList(@RequestBody List<MessageDto> messageDtoList) throws Exception {
        for (MessageDto dto : messageDtoList) {
            dto.setSentAt(LocalDateTime.now());
        }
        messageService.addList(messageDtoList);
    }

    @PutMapping("/updateMessage/{idMessage}")
    public MessageDto updateMessage(@RequestBody MessageDto newMessageDTO, @PathVariable Long idMessage) throws Exception {
        return messageService.update(newMessageDTO,idMessage);
    }

    @DeleteMapping("/deleteMessage/{idMessage}")
    public void deleteMessage(@PathVariable Long idMessage) throws Exception {
        messageService.delete(idMessage);
    }

    @GetMapping("/userMessages/{id}")
    public List<MessageDto> getMessagesForUser(@PathVariable Long id) {
        UserProfile user = userProfileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return messageService.getAllMessagesForUser(user);
    }
}
