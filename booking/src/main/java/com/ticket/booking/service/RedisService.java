package com.ticket.booking.service;


import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RedisService {

    private final RedisTemplate redisTemplate;

    public Boolean lockSeatsIfAbsent(Long eventId, List<String> seats) {

        for (String seat : seats) {

            String key = "lock:event:" + eventId + ":seat:" + seat;

            Boolean locked = redisTemplate.opsForValue()
                    .setIfAbsent(key, "locked", Duration.ofMinutes(2));

            if (Boolean.FALSE.equals(locked)) {
                unlockSeats(eventId, seats);
                return false;
            }
        }

        return true;
    }

    public void unlockSeats(Long eventId, List<String> seats) {

        for (String seat : seats) {
            String key = "lock:event:" + eventId + ":seat:" + seat;
            redisTemplate.delete(key);
        }

    }

}
