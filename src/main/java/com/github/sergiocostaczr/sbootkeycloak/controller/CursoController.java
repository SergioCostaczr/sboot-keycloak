package com.github.sergiocostaczr.sbootkeycloak.controller;

import com.github.sergiocostaczr.sbootkeycloak.model.Curso;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("cursos")
public class CursoController {


    @GetMapping("java")
    public ResponseEntity<Curso> cursoJava(){
        return ResponseEntity.ok(new Curso(UUID.randomUUID(), "Java"));
    }

    @GetMapping("spring-boot")
    public ResponseEntity<Curso> cursoSpringBoot(){
        return ResponseEntity.ok(new Curso(UUID.randomUUID(), "Spring Boot"));
    }

    @GetMapping("exclusivos")
    public ResponseEntity<List<Curso>> cursosExclusivo(){
        Curso angular = new Curso(UUID.randomUUID(), "Angular");
        Curso react = new Curso(UUID.randomUUID(), "React");
        Curso view = new Curso(UUID.randomUUID(), "view");
        return ResponseEntity.ok(List.of(angular,react,view));
    }

    @GetMapping("abertos")
    public ResponseEntity<List<Curso>> cursosAbertos(){
        Curso logicaDeProg = new Curso(UUID.randomUUID(), "Lógica de programação");
        Curso estruturaD = new Curso(UUID.randomUUID(), "Estrutura de dados");
        return ResponseEntity.ok(List.of(logicaDeProg,estruturaD));
    }




}
