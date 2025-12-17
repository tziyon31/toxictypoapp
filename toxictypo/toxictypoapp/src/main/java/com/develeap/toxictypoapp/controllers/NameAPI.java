package com.develeap.toxictypoapp.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/api/name")
public class NameAPI {
    
    // In-memory storage for the last set name
    private static String lastName = null;

    @RequestMapping(method = RequestMethod.POST)
    @ResponseBody
    public Map<String, String> setName(@RequestParam("name") String name) {
        Map<String, String> ret = new HashMap<>();
        lastName = name;
        ret.put("status", "success");
        ret.put("name", name);
        ret.put("message", "Name set successfully");
        return ret;
    }

    @RequestMapping(method = RequestMethod.GET)
    @ResponseBody
    public Map<String, String> getName() {
        Map<String, String> ret = new HashMap<>();
        if (lastName != null) {
            ret.put("name", lastName);
            ret.put("status", "found");
        } else {
            ret.put("name", null);
            ret.put("status", "not_set");
            ret.put("message", "No name has been set yet");
        }
        return ret;
    }
}

