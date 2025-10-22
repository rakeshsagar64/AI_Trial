package com.generative.genui.dto;

import java.util.List;

public class UiResponse {
    private String component; // e.g. "color_picker", "dropdown"
    private List<String> options; // e.g. list of colors or years

    public UiResponse() {}

    public UiResponse(String component, List<String> options) {
        this.component = component;
        this.options = options;
    }

    // Getters and setters
    public String getComponent() { return component; }
    public void setComponent(String component) { this.component = component; }

    public List<String> getOptions() { return options; }
    public void setOptions(List<String> options) { this.options = options; }
}
