package org.example.telegramhabit.controller;

import lombok.RequiredArgsConstructor;
import org.example.telegramhabit.dto.ActivityReactionRequest;
import org.example.telegramhabit.dto.ActivityReactionSummaryResponse;
import org.example.telegramhabit.dto.ActivityResponse;
import org.example.telegramhabit.entity.UserEntity;
import org.example.telegramhabit.security.SecurityUtils;
import org.example.telegramhabit.service.ActivityReactionService;
import org.example.telegramhabit.service.ActivityService;
import org.example.telegramhabit.service.UserService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/activity")
// Что делает: описывает ключевой компонент backend-слоя приложения.
// Как делает: объявляет структуру и контракт, который используют остальные части системы.
public class ActivityController {

    private final ActivityService activityService;
    private final ActivityReactionService activityReactionService;
    private final UserService userService;

    @GetMapping
    // Что делает: читает и возвращает данные для API или внутренней логики.
    // Как делает: делает запрос к репозиторию, при необходимости фильтрует и маппит результат.
    public List<ActivityResponse> list() {
        UserEntity user = userService.requireById(SecurityUtils.currentUserId());
        return activityService.list(user);
    }

    @GetMapping("/{activityId}/reactions")
    // Что делает: читает и возвращает данные для API или внутренней логики.
    // Как делает: делает запрос к репозиторию, при необходимости фильтрует и маппит результат.
    public List<ActivityReactionSummaryResponse> reactions(@PathVariable UUID activityId) {
        UserEntity user = userService.requireById(SecurityUtils.currentUserId());
        return activityReactionService.listForActivity(user, activityId);
    }

    @PostMapping("/{activityId}/reactions")
    // Что делает: преобразует или обновляет данные по правилам сервиса.
    // Как делает: применяет правила преобразования, затем сохраняет или возвращает обновлённые данные.
    public List<ActivityReactionSummaryResponse> toggleReaction(
            @PathVariable UUID activityId,
            @Valid @RequestBody ActivityReactionRequest request
    ) {
        UserEntity user = userService.requireById(SecurityUtils.currentUserId());
        return activityReactionService.toggleForActivity(user, activityId, request.emoji());
    }
}
