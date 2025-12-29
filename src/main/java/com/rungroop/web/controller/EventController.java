package com.rungroop.web.controller;

import com.rungroop.web.dto.ClubDto;
import com.rungroop.web.dto.EventDto;
import com.rungroop.web.model.Event;
import com.rungroop.web.model.UserEntity;
import com.rungroop.web.security.SecurityUtil;
import com.rungroop.web.service.ClubService;
import com.rungroop.web.service.UserService;
import jakarta.validation.Valid;
import org.springframework.ui.Model;
import com.rungroop.web.service.EventService;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class EventController {

    private EventService eventService;
    private UserService userService;
    private ClubService clubService;

    public EventController(EventService eventService, UserService userService, ClubService clubService) {
        this.eventService = eventService;
        this.userService = userService;
        this.clubService = clubService;
    }

    @GetMapping("/events/{clubId}/new")
    public String createEventForm(@PathVariable("clubId") Long clubId, Model model){
        Event event = new Event();
        model.addAttribute("clubId", clubId);
        model.addAttribute("event", event);
        return "events-create";
    }

    @GetMapping("/events")
    public String listEvents(Model model){
        List<EventDto> events = eventService.findAllEvents();
        String username = SecurityUtil.getSessionUser();
        if (username != null){
            UserEntity user = userService.findByUsername(username);
            model.addAttribute("user", user);
        }
        model.addAttribute("events", events);
        return "events-list";
    }

    @GetMapping("/events/{clubId}/{eventId}")
    public String eventDetails(@PathVariable("clubId") Long clubId,
                               @PathVariable("eventId") Long eventId,
                               Model model){
        String username = SecurityUtil.getSessionUser();
        if (username != null){
            UserEntity user = userService.findByUsername(username);
            model.addAttribute("user", user);
        }
        EventDto event = eventService.findEventById(eventId);
        ClubDto club = clubService.findClubById(clubId);
        model.addAttribute("event", event);
        model.addAttribute("club", club);
        return "events-detail";
    }

    @GetMapping("/events/{clubId}/{eventId}/edit")
    public String editEventForm(@PathVariable("clubId") Long clubId,
                               @PathVariable("eventId") Long eventId,
                               Model model){
        EventDto event = eventService.findEventById(eventId);
        ClubDto club = clubService.findClubById(clubId);
        model.addAttribute("event", event);
        model.addAttribute("club", club);
        return "events-edit";
    }

    @GetMapping("/events/{clubId}/{eventId}/delete")
    public String deleteEvent(@PathVariable("clubId") Long clubId,
                              @PathVariable("eventId") Long eventId){
        eventService.deleteEvent(eventId);
        return "redirect:/clubs/" + clubId;
    }

    @PostMapping("/events/{clubId}/{eventId}/edit")
    public String editEvent(@PathVariable("clubId") Long clubId,
                            @PathVariable("eventId") Long eventId,
                            @Valid @ModelAttribute ("event") EventDto event,
                            BindingResult result){
        if(result.hasErrors()){
            return "events-edit";
        }
        // event es el objeto obtenido del formulario por lo que no tiene ID
        event.setId(eventId);
        eventService.updateEvent(clubId, event);
        return "redirect:/events/" + clubId + "/" + eventId;
    }

    @PostMapping("/events/{clubId}/new")
    public String createEvent(@PathVariable("clubId") Long clubId,
                              @ModelAttribute("event")EventDto eventDto){
        eventService.createEvent(clubId, eventDto);
        return "redirect:/clubs/" + clubId;
    }
}
