package com.rungroop.web.service;

import com.rungroop.web.dto.EventDto;
import com.rungroop.web.model.Event;
import jakarta.validation.Valid;

import java.util.List;

public interface EventService {
    void createEvent(Long clubId, EventDto eventDto);
    List<EventDto> findAllEvents();

    EventDto findEventById(Long eventId);

    void updateEvent(Long clubId, EventDto event);

    void deleteEvent(Long eventId);
}
