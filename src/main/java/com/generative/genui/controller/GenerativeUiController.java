package com.generative.genui.controller;

import com.generative.genui.dto.UiResponse;
import com.generative.genui.service.GenerativeUiService;
import com.generative.genui.service.OpenAiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/ui")
public class GenerativeUiController {

    @Autowired
    private OpenAiService openAiService;

    @PostMapping("/generate")
    public String generateUi(@RequestBody InputRequest request) {
        return openAiService.getStructuredData(request.getInput());
    }

    public static class InputRequest {
        private String input;

        public String getInput() { return input; }
        public void setInput(String input) { this.input = input; }
    }
}
