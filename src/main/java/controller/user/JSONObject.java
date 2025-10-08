/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller.user;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Admin
 */
class JSONObject {
    private final Map<String, Object> map = new HashMap<>();

    public void put(String key, Object value) {
        map.put(key, value);
    }

    @Override
    public String toString() {
        return map.toString(); // Tạm thời cho debug, nên dùng thư viện thật để ra JSON đúng định dạng
    }
}
