package com.company.project.core;

import java.util.HashMap;
import java.util.Map;

public class ScenarioContext {
    private static final ThreadLocal<Map<String, Object>> CONTEXT = ThreadLocal.withInitial(HashMap::new);

    public static void put(String key, Object value) { CONTEXT.get().put(key, value); }
    public static Object get(String key) { return CONTEXT.get().get(key); }
    public static String getString(String key) { return String.valueOf(get(key)); }
    public static void clear() { CONTEXT.remove(); }
}
