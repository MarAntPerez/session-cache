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
public class Connection {

    private Jedis jedis;

    public void connect(String host, String port, String psw) {
        jedis = new Jedis(host, Integer.parseInt(port));

        if (psw != null && !psw.isEmpty()) {
            jedis.auth(psw);
        }

        jedis.ping();
    }

    public Jedis getConnection() {
        if (jedis == null) {
            throw new IllegalStateException("No fue posible conectarse a Redis");
        }
        return jedis;
    }

}
