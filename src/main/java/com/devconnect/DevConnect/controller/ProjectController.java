package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.project.*;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {
    private final ProjectService service;
    public ProjectController(ProjectService service){this.service=service;}
    @GetMapping public ResponseEntity<List<ProjectResponseDTO>> getAllProjects(){return ResponseEntity.ok(service.getAllProjects());}
    @GetMapping("/{id}") public ResponseEntity<ProjectResponseDTO> getProjectById(@PathVariable Long id){return ResponseEntity.ok(service.getProjectById(id));}
    @GetMapping("/search") public ResponseEntity<List<ProjectResponseDTO>> getProjectsBySkill(@RequestParam String skill){return ResponseEntity.ok(service.getProjectsBySkill(skill));}
    @GetMapping("/developers/{id}") public ResponseEntity<List<ProjectResponseDTO>> getProjectsByDeveloperId(@PathVariable Long id){return ResponseEntity.ok(service.getProjectsByDeveloperId(id));}
    @PostMapping public ResponseEntity<ProjectResponseDTO> createProject(@RequestBody ProjectRequestDTO request){return ResponseEntity.status(HttpStatus.CREATED).body(service.createProject(request));}
    @PutMapping("/{id}") public ResponseEntity<ProjectResponseDTO> replaceProject(@PathVariable Long id,@RequestBody UpdateProjectRequestDTO request){return ResponseEntity.ok(service.replaceProject(id,request));}
    @PatchMapping("/{id}") public ResponseEntity<ProjectResponseDTO> patchProject(@PathVariable Long id,@RequestBody PatchProjectRequestDTO request){return ResponseEntity.ok(service.patchProject(id,request));}
}
