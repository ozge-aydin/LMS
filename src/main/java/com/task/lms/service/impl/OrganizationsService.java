package com.task.lms.service.impl;

import com.task.lms.common.GeneralException;
import com.task.lms.model.dto.CreateOrganizationsRequest;
import com.task.lms.model.dto.UpdateOrganizationsRequest;
import com.task.lms.model.entity.Brands;
import com.task.lms.model.entity.Organizations;
import com.task.lms.repository.IBrandsRepository;
import com.task.lms.repository.IClassroomsRepository;
import com.task.lms.repository.IOrganizationsRepository;
import com.task.lms.repository.IUserRepository;
import com.task.lms.service.IOrganizationsService;
import com.task.lms.utils.Notification;
import com.task.lms.utils.enums.NotificationMessage;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

import static com.task.lms.utils.enums.EventType.*;

@Service
public class OrganizationsService implements IOrganizationsService {

    private final IOrganizationsRepository organizationsRepository;
    private final IUserRepository userRepository;
    private final IClassroomsRepository classroomsRepository;
    private final IBrandsRepository brandsRepository;
    private final AuditEventService auditEventService;

    public OrganizationsService(IOrganizationsRepository organizationsRepository, IUserRepository userRepository, IClassroomsRepository classroomsRepository, AuditEventService auditEventService, IBrandsRepository brandsRepository) {
        this.organizationsRepository = organizationsRepository;
        this.userRepository = userRepository;
        this.classroomsRepository = classroomsRepository;
        this.brandsRepository = brandsRepository;
        this.auditEventService = auditEventService;
    }

    @Override
    public Organizations save(Organizations organizations) {
        return organizationsRepository.save(organizations);
    }

    @Override
    public Organizations findById(UUID id) {
        isOrganization(id);
        return organizationsRepository.findById(id).get();
    }

    @Override
    public List<Organizations> findAll() {
        return organizationsRepository.findAll();
    }

    @Override
    public void deleteById(UUID id) {
        Organizations organization = isOrganization(id);
        checkDeleteOrganization(id);
        auditEventService.create(DELETE, organization);
        organizationsRepository.deleteById(id);
    }

    @Transactional
    public Organizations createOrganization(CreateOrganizationsRequest createOrganizationsRequest) {
        Organizations organization = new Organizations();
        organization.setName(createOrganizationsRequest.getName());
        organization.setBrand(getBrand(createOrganizationsRequest.getBrandId()));
        auditEventService.create(CREATE, organization);
        return save(organization);
    }

    @Transactional
    public Organizations updateOrganization(UUID id, UpdateOrganizationsRequest updateOrganizationsRequest) {
        Organizations organization = isOrganization(id);
        organization.setName(updateOrganizationsRequest.getName());
        organization.setBrand(getBrand(updateOrganizationsRequest.getBrandId()));
        auditEventService.create(UPDATE, organization);
        return save(organization);
    }

    private Organizations isOrganization(UUID id){
        Organizations organization = organizationsRepository.findById(id)
               .orElseThrow(() -> new GeneralException(new Notification(NotificationMessage.ORGANIZATION_NOT_FOUND)));
        return organization;
    }

    private Brands getBrand(UUID id){
        Brands brand = brandsRepository.findById(id)
                .orElseThrow(() -> new GeneralException(new Notification(NotificationMessage.BRAND_NOT_FOUND)));
        return brand;
    }

    private void checkDeleteOrganization(UUID id){
        // Organizasyon silinmeden önce bağlı Classroom olup olmadığı kontrol edilmelidir
        if (classroomsRepository.existsByOrganizationId(id)) {
            throw new GeneralException(new Notification(NotificationMessage.ORGANIZATION_HAS_CLASSROOM));
        }
        // Organizasyon silinmeden önce bağlı user olup olmadığı kontrol edilmelidir
        if (userRepository.existsByOrganizationId(id)) {
            throw new GeneralException(new Notification(NotificationMessage.ORGANIZATION_HAS_USER));
        }
    }
}
