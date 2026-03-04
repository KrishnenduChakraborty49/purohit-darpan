package com.purohitdarpan.scripture.controller;

import com.purohitdarpan.scripture.dto.ScriptureRequest;
import com.purohitdarpan.scripture.dto.ScriptureResponse;
import com.purohitdarpan.scripture.service.ScriptureService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/scripture")
@RequiredArgsConstructor
public class ScriptureController {
    private final ScriptureService scriptureService;

    // 🔐 ADMIN ONLY
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ScriptureResponse> create(
            @RequestBody ScriptureRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(scriptureService.createScripture(request));
    }

    // 🔐 ALL AUTHENTICATED USERS
    @GetMapping
    public ResponseEntity<List<ScriptureResponse>> getAll() {
        return ResponseEntity.ok(scriptureService.getAllScriptures());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ScriptureResponse> getById(
            @PathVariable Long id) {

        return ResponseEntity.ok(scriptureService.getById(id));
    }

    // 🔐 ADMIN ONLY
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {

        scriptureService.deleteScripture(id);
        return ResponseEntity.ok("Deleted successfully");
    }
}
