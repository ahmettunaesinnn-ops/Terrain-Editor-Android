package com.xckeji.bj.model;

import java.util.HashMap;
import java.util.Map;

/** 国家 ID -> 名称（军团段 0x4 的国家代码）。 */
public class CountryData {
    private static final Map<Integer, String> NAMES = new HashMap<>();

    static {
        NAMES.put(1, "İngiltere"); NAMES.put(2, "Fransa"); NAMES.put(3, "Almanya"); NAMES.put(4, "Batı Almanya");
        NAMES.put(5, "SSCB"); NAMES.put(6, "ABD"); NAMES.put(7, "İtalya"); NAMES.put(8, "Çin Cumhuriyeti");
        NAMES.put(9, "Çin"); NAMES.put(10, "Japonya"); NAMES.put(11, "Finlandiya"); NAMES.put(12, "Polonya");
        NAMES.put(13, "Yugoslavya"); NAMES.put(14, "Kanada"); NAMES.put(15, "Avustralya"); NAMES.put(16, "Norveç");
        NAMES.put(17, "İsveç"); NAMES.put(18, "Danimarka"); NAMES.put(19, "Hollanda"); NAMES.put(20, "Belçika");
        NAMES.put(21, "İspanya"); NAMES.put(22, "Portekiz"); NAMES.put(23, "Macaristan"); NAMES.put(24, "Romanya");
        NAMES.put(25, "Bulgaristan"); NAMES.put(26, "İsviçre"); NAMES.put(27, "Yunanistan"); NAMES.put(28, "Türkiye");
        NAMES.put(29, "Suudi Arabistan"); NAMES.put(30, "Irak"); NAMES.put(31, "İran"); NAMES.put(32, "Hindistan");
        NAMES.put(33, "Tayland"); NAMES.put(34, "Moğolistan"); NAMES.put(35, "Kuzey Kore"); NAMES.put(36, "Güney Kore");
        NAMES.put(37, "Meksika"); NAMES.put(38, "Küba"); NAMES.put(39, "Kolombiya"); NAMES.put(40, "Brezilya");
        NAMES.put(41, "Bolivya"); NAMES.put(42, "Venezuela"); NAMES.put(43, "Peru"); NAMES.put(44, "Şili");
        NAMES.put(45, "Arjantin"); NAMES.put(46, "Mısır"); NAMES.put(47, "Liberya"); NAMES.put(48, "Kara Akrep");
    }

    public static String name(int countryId) {
        String n = NAMES.get(countryId);
        return n != null ? n : ("Ülke" + countryId);
    }

    /**
     * 用模组里的 CountrySettings.json 覆盖/扩充国家名（[{Id,Name,...}]）。
     * 内置 assets 里没有这个文件，没导入模组时不会调用。
     */
    public static void load(byte[] jsonBytes) {
        if (jsonBytes == null || jsonBytes.length == 0) return;
        try {
            org.json.JSONArray arr = new org.json.JSONArray(new String(jsonBytes, "UTF-8"));
            for (int i = 0; i < arr.length(); i++) {
                org.json.JSONObject o = arr.optJSONObject(i);
                if (o == null) continue;
                int id = o.optInt("Id", 0);
                String nm = o.optString("Name", "");
                if (id > 0 && !nm.trim().isEmpty()) NAMES.put(id, nm.trim());
            }
        } catch (Exception ignored) {
        }
    }

    /** 添加自定义国家（供“添加国家”功能使用，可覆盖/新增 ID）。 */
    public static void addCountry(int countryId, String name) {
        if (countryId > 0 && name != null && !name.trim().isEmpty()) {
            NAMES.put(countryId, name.trim());
        }
    }
}
