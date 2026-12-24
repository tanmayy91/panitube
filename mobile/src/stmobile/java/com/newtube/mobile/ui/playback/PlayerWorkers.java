package com.newtube.mobile.ui.playback;

import androidx.annotation.Nullable;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

final class PlayerWorkers {
    static final ExecutorService POOL = Executors.newCachedThreadPool();

    private PlayerWorkers() {
    }

    static void findAll(@Nullable Object node, String key, List<JSONObject> out) {
        if (node instanceof JSONObject) {
            JSONObject object = (JSONObject) node;
            for (Iterator<String> keys = object.keys(); keys.hasNext(); ) {
                String name = keys.next();
                Object value = object.opt(name);
                if (name.equals(key) && value instanceof JSONObject) {
                    out.add((JSONObject) value);
                }
                findAll(value, key, out);
            }
        } else if (node instanceof JSONArray) {
            JSONArray array = (JSONArray) node;
            for (int i = 0; i < array.length(); i++) {
                findAll(array.opt(i), key, out);
            }
        }
    }
}
