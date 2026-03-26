package LLMDemo.demo.controller;

import org.springframework.ai.anthropic.AnthropicChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/anthropic")
@CrossOrigin("*")
public class AnthropicController {

    private final AnthropicChatModel chatModel;

    public AnthropicController(AnthropicChatModel chatModel){
        this.chatModel = chatModel;
    }

    @GetMapping("/{message}")
    public ResponseEntity<String> getAnswer(@PathVariable String message){
        try {
            String response = chatModel.call(message);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.ok("⚠️ Anthropic Error: " + e.getMessage());
        }
    }
}
