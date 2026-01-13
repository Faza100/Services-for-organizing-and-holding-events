package com.example.event_notificator.dto.kafka;

import java.time.LocalDateTime;
import java.util.List;

import com.example.event_notificator.enams.EventStatus;
import com.fasterxml.jackson.annotation.JsonFormat;

public class EventChangeMessage {

    private Long evntId;
    private List<Long> users;
    private Long ownerId;
    private Long changedById;
    private FieldChange<String> name;
    private FieldChange<Integer> maxPlaces;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private FieldChange<LocalDateTime> date;
    private FieldChange<Integer> cost;
    private FieldChange<Integer> duration;
    private FieldChange<Long> locationId;
    private FieldChange<EventStatus> status;

    public EventChangeMessage(Long evntId, List<Long> users, Long ownerId, Long changedById) {
        this.evntId = evntId;
        this.users = users;
        this.ownerId = ownerId;
        this.changedById = changedById;
    }

    public EventChangeMessage() {

    }

    public Long getEventId() {
        return evntId;
    }

    public void setEventId(Long evntId) {
        this.evntId = evntId;
    }

    public List<Long> getUsers() {
        return users;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public Long getChangedById() {
        return changedById;
    }

    public FieldChange<String> getName() {
        return name;
    }

    public void setName(FieldChange<String> name) {
        this.name = name;
    }

    public FieldChange<Integer> getMaxPlaces() {
        return maxPlaces;
    }

    public void setMaxPlaces(FieldChange<Integer> maxPlaces) {
        this.maxPlaces = maxPlaces;
    }

    public FieldChange<LocalDateTime> getDate() {
        return date;
    }

    public void setDate(FieldChange<LocalDateTime> date) {
        this.date = date;
    }

    public FieldChange<Integer> getCost() {
        return cost;
    }

    public void setCost(FieldChange<Integer> cost) {
        this.cost = cost;
    }

    public FieldChange<Integer> getDuration() {
        return duration;
    }

    public void setDuration(FieldChange<Integer> duration) {
        this.duration = duration;
    }

    public FieldChange<Long> getLocationId() {
        return locationId;
    }

    public void setLocationId(FieldChange<Long> locationId) {
        this.locationId = locationId;
    }

    public FieldChange<EventStatus> getStatus() {
        return status;
    }

    public void setStatus(FieldChange<EventStatus> status) {
        this.status = status;
    }

}
