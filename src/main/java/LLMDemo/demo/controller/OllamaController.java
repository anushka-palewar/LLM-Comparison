package LLMDemo.demo.controller;

import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ollama")
@CrossOrigin("*")
public class OllamaController {

    private final OllamaChatModel chatModel;

    public OllamaController(OllamaChatModel chatModel){
        this.chatModel = chatModel;
    }

    @GetMapping("/{message}")
    public ResponseEntity<String> getAnswer(@PathVariable String message){
        try {
            String response = chatModel.call(message);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.ok("⚠️ Ollama Error: " + e.getMessage());
        }
    }
}