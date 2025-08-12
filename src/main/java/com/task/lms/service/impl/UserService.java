package com.task.lms.service.impl;

import com.task.lms.common.GeneralException;
import com.task.lms.model.dto.CreateUsersRequest;
import com.task.lms.model.dto.PasswordChangeDTO;
import com.task.lms.model.dto.UpdateUsersRequest;
import com.task.lms.model.entity.Classrooms;
import com.task.lms.model.entity.Organizations;
import com.task.lms.model.entity.ProfileTypes;
import com.task.lms.model.entity.Users;
import com.task.lms.repository.IClassroomsRepository;
import com.task.lms.repository.IOrganizationsRepository;
import com.task.lms.repository.IProfileTypeRepository;
import com.task.lms.repository.IUserRepository;
import com.task.lms.service.IUserService;
import com.task.lms.utils.GeneralUtils;
import com.task.lms.utils.Notification;
import com.task.lms.utils.enums.NotificationMessage;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;
import java.util.UUID;

import static com.task.lms.utils.enums.EventType.*;


@Service
public class UserService implements IUserService {

    private final IUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final IOrganizationsRepository organizationsRepository;
    private final IClassroomsRepository classroomsRepository;
    private final IProfileTypeRepository profileTypeRepository;
    private final AuditEventService auditEventService;

    public UserService(IUserRepository userRepository, PasswordEncoder passwordEncoder, AuditEventService auditEventService, IOrganizationsRepository organizationsRepository, IClassroomsRepository classroomsRepository, IProfileTypeRepository profileTypeRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.organizationsRepository = organizationsRepository;
        this.classroomsRepository = classroomsRepository;
        this.profileTypeRepository = profileTypeRepository;
        this.auditEventService = auditEventService;
    }

    @Override
    @CachePut(value = "users", key = "#result.id") // Yeni kaydedilen user cache’e ekle
    public Users save(Users user) {
        return userRepository.save(user);
    }

    @Override
    @Cacheable(value = "users", key = "#id")  // Cache’de varsa al, yoksa veritabanından çek ve cache’e koy
    public Users findById(UUID id) {
        Users user = isUser(id);
        return userRepository.findById(id).get();
    }

    @Override
    @Cacheable(value = "usersList")  // Tüm kullanıcılar cache’lenir
    public List<Users> findAll() {
        return userRepository.findAll();
    }

    @Override
    @CacheEvict(value = "users", key = "#id")  // Silerken cache temizlenir
    public void deleteById(UUID id) {
        Users user = isUser(id);
        auditEventService.create(DELETE, user);
        userRepository.deleteById(id);
    }

    @Override
    public Users findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Transactional
    public void changePassword(PasswordChangeDTO passwordChangeDto) {

        Users user = userRepository.findByEmail(passwordChangeDto.getEmail());

        if (GeneralUtils.valueNullOrEmpty(passwordChangeDto.getEmail())) {
            throw new GeneralException(new Notification(NotificationMessage.NO_SESSION));
        }
        if (!passwordEncoder.matches(passwordChangeDto.getCurrentPassword(), user.getPassword())) {
            throw new GeneralException(new Notification(NotificationMessage.WRONG_PASSWORD));
        }
        if (passwordChangeDto.getCurrentPassword().equals(passwordChangeDto.getNewPassword())) {
            throw new GeneralException(new Notification(NotificationMessage.INVALID_OLD_PASSWORD));
        }
        auditEventService.create(PASSWORD_CHANGED, user);
        user.setPassword(passwordEncoder.encode(passwordChangeDto.getNewPassword()));
        userRepository.save(user);
    }

    @Transactional
    public Users createUser(CreateUsersRequest createUsersRequest) {
        Users user = new Users();
        user.setEmail(createUsersRequest.getEmail());
        user.setPassword(passwordEncoder.encode(createUsersRequest.getPassword()));
        user.setFirstName(createUsersRequest.getFirstName());
        user.setLastName(createUsersRequest.getLastName());
        user.setOrganization(getOrganization(createUsersRequest.getOrganizationId()));
        user.setClassroom(getClassroom(createUsersRequest.getClassroomId()));
        user.setProfile(getProfileType(createUsersRequest.getProfileId()));
        auditEventService.create(CREATE, user);
        return save(user);
    }

    @Transactional
    public Users updateUser(UUID id, UpdateUsersRequest updateUsersRequest) {
        Users user = isUser(id);
        user.setFirstName(updateUsersRequest.getFirstName());
        user.setLastName(updateUsersRequest.getLastName());
        user.setEmail(updateUsersRequest.getEmail());
        user.setOrganization(getOrganization(updateUsersRequest.getOrganizationId()));
        user.setClassroom(getClassroom(updateUsersRequest.getClassroomId()));
        user.setProfile(getProfileType(updateUsersRequest.getProfileId()));
        auditEventService.create(UPDATE, user);
        return save(user);
    }

    private Users isUser(UUID id){
        Users user = userRepository.findById(id)
                .orElseThrow(() -> new GeneralException(new Notification(NotificationMessage.USER_NOT_FOUND)));
        return user;
    }

    private ProfileTypes getProfileType(Integer id) {
        ProfileTypes profileType = profileTypeRepository.findById(id)
                .orElseThrow(() -> new GeneralException(new Notification(NotificationMessage.PROFILE_NOT_FOUND)));
        return profileType;
    }

    private Organizations getOrganization(UUID id) {
        Organizations organization = organizationsRepository.findById(id)
                .orElseThrow(() -> new GeneralException(new Notification(NotificationMessage.ORGANIZATION_NOT_FOUND)));
        return organization;
    }

    private Classrooms getClassroom(UUID id) {
        Classrooms classroom =  classroomsRepository.findById(id)
                .orElseThrow(() -> new GeneralException(new Notification(NotificationMessage.CLASSROOM_NOT_FOUND)));
        return classroom;
    }

}
