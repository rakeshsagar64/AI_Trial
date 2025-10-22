package com.generative.genui.service;


import com.generative.genui.dto.UiResponse;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class GenerativeUiService {

    // Hardcoded options for demo
    private static final List<String> COLORS = Arrays.asList("Black", "White", "Red", "Blue");
    private static final List<String> YEARS = Arrays.asList("2004", "2005", "2006", "2007");

    public UiResponse getUiForInput(String input) {
        input = input.toLowerCase();

        if (input.contains("2006") && input.contains("mercedes benz")) {
            return new UiResponse("color_picker", COLORS);
        } else if (input.contains("black") && input.contains("mercedes benz")) {
            return new UiResponse("dropdown", YEARS);
        } else {
            return new UiResponse("none", null);
        }
    }
}
