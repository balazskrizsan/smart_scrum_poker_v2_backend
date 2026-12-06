package org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AccessLevel;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.account_module.services.IdsUserService;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.entities.StoryPointConfig;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.exceptions.PokerException;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.repositories.StoryPointConfigRepository;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.ConfigCreateRequest;
import org.kbalazs.smart_scrum_poker_backend_native.socket_domain.poker_module.value_objects.ConfigUpdateRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ConfigService
{
    StoryPointConfigRepository storyPointConfigRepository;
    ObjectMapper objectMapper;

    public @NonNull List<StoryPointConfig> list(@NonNull UUID idsUserId)
    {
        return storyPointConfigRepository.findAllByCreatedByIn(List.of(IdsUserService.SERVICE_USER_ID, idsUserId));
    }

    public @NonNull List<StoryPointConfig> listOwn(@NonNull UUID idsUserId)
    {
        return storyPointConfigRepository.findAllByCreatedByIn(List.of(idsUserId));
    }

    public @NonNull StoryPointConfig getOwnedById(long configId, @NonNull UUID idsUserId)
        throws PokerException
    {
        Optional<StoryPointConfig> config = storyPointConfigRepository.findById(configId);
        if (config.isEmpty())
        {
            throw new PokerException("Story point config not found: id#" + configId);
        }

        if (!config.get().createdBy().equals(idsUserId))
        {
            throw new PokerException("Story point config can only be accessed by its owner: id#" + configId);
        }

        return config.get();
    }

    public void delete(long configId, @NonNull UUID idsUserId)
        throws PokerException
    {
        getOwnedById(configId, idsUserId);

        storyPointConfigRepository.deleteById(configId);
    }

    public @NonNull StoryPointConfig update(@NonNull ConfigUpdateRequest request, @NonNull UUID idsUserId)
        throws PokerException
    {
        StoryPointConfig existing = getOwnedById(request.configId(), idsUserId);

        try
        {
            StoryPointConfig updated = new StoryPointConfig(
                existing.id(),
                request.name(),
                objectMapper.writeValueAsString(request.sizesConfig()),
                objectMapper.writeValueAsString(request.dimensionsConfig()),
                objectMapper.writeValueAsString(request.pointsMapping()),
                existing.createdAt(),
                existing.createdBy()
            );

            storyPointConfigRepository.update(updated);

            return updated;
        }
        catch (Exception e)
        {
            throw new RuntimeException("Failed to update story point config: " + e.getMessage(), e);
        }
    }

    public StoryPointConfig create(@NonNull ConfigCreateRequest request, @NonNull UUID createdBy)
    {
        try
        {
            String sizesConfigJson = objectMapper.writeValueAsString(request.sizesConfig());
            String dimensionsConfigJson = objectMapper.writeValueAsString(request.dimensionsConfig());
            String pointsMappingJson = objectMapper.writeValueAsString(request.pointsMapping());

            StoryPointConfig config = new StoryPointConfig(
                null,
                request.name(),
                sizesConfigJson,
                dimensionsConfigJson,
                pointsMappingJson,
                LocalDateTime.now(),
                createdBy
            );

            return storyPointConfigRepository.create(config);
        }
        catch (Exception e)
        {
            throw new RuntimeException("Failed to create story point config: " + e.getMessage(), e);
        }
    }
}
