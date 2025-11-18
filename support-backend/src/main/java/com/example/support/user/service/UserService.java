package com.example.support.user.service;

import com.example.support.common.exception.NotFoundException;
import com.example.support.user.dto.UserCreateRequest;
import com.example.support.user.dto.UserResponse;
import com.example.support.user.dto.UserUpdateRequest;
import com.example.support.user.entity.UserEntity;
import com.example.support.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse create(UserCreateRequest request) {
        UserEntity entity = new UserEntity();
        entity.setNombres(request.getNombres());
        entity.setApellidos(request.getApellidos());
        UserEntity saved = userRepository.save(entity);
        return toResponse(saved);
    }

    public UserResponse update(UUID id, UserUpdateRequest request) {
        UserEntity entity = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado"));

        entity.setNombres(request.getNombres());
        entity.setApellidos(request.getApellidos());

        UserEntity saved = userRepository.save(entity);
        return toResponse(saved);
    }

    public void delete(UUID id) {
        if (!userRepository.existsById(id)) {
            throw new NotFoundException("Usuario no encontrado");
        }
        userRepository.deleteById(id);
    }

    public UserResponse getById(UUID id) {
        UserEntity entity = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado"));
        return toResponse(entity);
    }

    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private UserResponse toResponse(UserEntity entity) {
        UserResponse resp = new UserResponse();
        resp.setId(entity.getId());
        resp.setNombres(entity.getNombres());
        resp.setApellidos(entity.getApellidos());
        resp.setFechaCreacion(entity.getFechaCreacion());
        resp.setFechaActualizacion(entity.getFechaActualizacion());
        return resp;
    }
}
