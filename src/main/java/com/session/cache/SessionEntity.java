/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.session.cache;

import redis.clients.jedis.Jedis;

/**
 *
 * @author Mar
 */
public class SessionEntity {
    
    private final Jedis jedis;

    public SessionEntity(Jedis jedis) {
        this.jedis = jedis;
    }
    
    public void save(String key, String session, long ttlSeconds){
        jedis.setex(key, ttlSeconds, session);
    }
    
    public String get(String key){
        return jedis.get(key);
    }
    
    public void delete(String key){
        jedis.del(key);
    }
    
}
