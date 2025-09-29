package roychan.gill.java.time.entity;

import java.time.LocalDateTime;

public class TimeEntity {

    private  Integer ID;
    private LocalDateTime created_at;
    private  LocalDateTime expired_at;
    private  Boolean is_expired;

    public TimeEntity(LocalDateTime created_at, LocalDateTime expired_at) {
        this.created_at = created_at;
        this.expired_at = expired_at;
    }

    public Integer getID() {
        return ID;
    }

    public void setID(Integer ID) {
        this.ID = ID;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }

    public LocalDateTime getExpired_at() {
        return expired_at;
    }

    public void setExpired_at(LocalDateTime expired_at) {
        this.expired_at = expired_at;
    }

    public Boolean getIs_expired() {
        return is_expired;
    }

    public void setIs_expired(Boolean is_expired) {
        this.is_expired = is_expired;
    }
}
