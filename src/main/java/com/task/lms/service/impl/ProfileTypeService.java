package com.task.lms.service.impl;

import com.task.lms.common.GeneralException;
import com.task.lms.model.entity.ProfileTypes;
import com.task.lms.repository.IProfileTypeRepository;
import com.task.lms.service.IProfileTypeService;
import com.task.lms.utils.Notification;
import com.task.lms.utils.enums.NotificationMessage;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.task.lms.utils.enums.EventType.*;

@Service
public class ProfileTypeService implements IProfileTypeService {

    private final IProfileTypeRepository profileTypeRepository;
    private final AuditEventService auditEventService;

    public ProfileTypeService(IProfileTypeRepository profileTypeRepository, AuditEventService auditEventService) {
        this.profileTypeRepository = profileTypeRepository;
        this.auditEventService = auditEventService;
    }

    @Override
    public ProfileTypes save(ProfileTypes profileTypes) {
        auditEventService.create(CREATE, profileTypes);
        return profileTypeRepository.save(profileTypes);
    }

    @Override
    public ProfileTypes findById(Integer id) {
        isProfile(id);
        return profileTypeRepository.findById(id).get();
    }

    @Override
    public ProfileTypes update(ProfileTypes profileTypes) {
        ProfileTypes profileType = isProfile(profileTypes.getId());
        auditEventService.create(UPDATE, profileType);
        return save(profileType);
    }

    @Override
    public List<ProfileTypes> findAll() {
        return profileTypeRepository.findAll();
    }

    @Override
    public void deleteById(Integer id) {
        ProfileTypes profileTypes = isProfile(id);
        auditEventService.create(DELETE, profileTypes);
        profileTypeRepository.deleteById(id);
    }

    private ProfileTypes isProfile(Integer id){
        ProfileTypes profileType = profileTypeRepository.findById(id)
                .orElseThrow(() -> new GeneralException(new Notification(NotificationMessage.PROFILE_NOT_FOUND)));
        return profileType;
    }
}
