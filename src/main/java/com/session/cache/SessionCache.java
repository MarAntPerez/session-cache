/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.session.cache;

/**
 *
 * @author Mar
 */
public class SessionCache {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        Connection conn = new Connection();
        conn.connect("localhost", "6379", "admin");
        
        SessionEntity session = new SessionEntity(conn.getConnection());
        session.save("llave", "usuario", 3600);
        
        String data = session.get("llave");
        System.out.println(data);
    }
}
