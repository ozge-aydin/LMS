package com.task.lms.service.impl;

import com.task.lms.common.GeneralException;
import com.task.lms.model.dto.CreateBrandsRequest;
import com.task.lms.model.dto.UpdateBrandsRequest;
import com.task.lms.model.entity.Brands;
import com.task.lms.repository.IBrandsRepository;
import com.task.lms.repository.IOrganizationsRepository;
import com.task.lms.service.IBrandsService;
import com.task.lms.utils.Notification;
import com.task.lms.utils.enums.NotificationMessage;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static com.task.lms.utils.enums.EventType.*;

@Service
public class BrandsService implements IBrandsService {

    private final IBrandsRepository  brandsRepository;
    private final IOrganizationsRepository  organizationsRepository;
    private final AuditEventService auditEventService;

    public BrandsService(IBrandsRepository brandsRepository, IOrganizationsRepository organizationsRepository, AuditEventService auditEventService) {
        this.brandsRepository = brandsRepository;
        this.organizationsRepository = organizationsRepository;
        this.auditEventService = auditEventService;
    }

    @Override
    public Brands save(Brands brands) {
        return brandsRepository.save(brands);
    }

    @Override
    public Brands findById(UUID id) {
        isBrand(id);
        return brandsRepository.findById(id).get();
    }

    @Override
    public List<Brands> findAll() {
        return brandsRepository.findAll();
    }

    @Override
    public void deleteById(UUID id) {
        Brands brand = isBrand(id);
        checkDeleteBrand(id);
        auditEventService.create(DELETE, brand);
        brandsRepository.deleteById(id);
    }

    @Transactional
    public Brands createBrand(CreateBrandsRequest createBrandsRequest) {
        Brands brand = new Brands();
        brand.setName(createBrandsRequest.getName());
        brand.setCode(generateNextCode());
        auditEventService.create(CREATE, brand);
        return save(brand);
    }

    @Transactional
    public Brands updateBrand(UUID id, UpdateBrandsRequest updateBrandsRequest) {
        Brands brand = isBrand(id);
        brand.setName(updateBrandsRequest.getName());
        auditEventService.create(UPDATE, brand);
        return save(brand);
    }

    private Brands isBrand(UUID id){
        Brands brand = brandsRepository.findById(id)
                .orElseThrow(() -> new GeneralException(new Notification(NotificationMessage.BRAND_NOT_FOUND)));
        return brand;
    }

    private void checkDeleteBrand(UUID id){
        // Brand silinmeden önce altında organizasyon olup olmadığı kontrol edilmelidir
        boolean hasOrganizations = organizationsRepository.existsByBrandId(id);
        if (hasOrganizations) {
            throw new GeneralException(new Notification(NotificationMessage.BRAND_HAS_ORGANIZATION));
        }
    }

    // "krm1", "krm2", ..., şeklinde devam eden code üretimi
    private String generateNextCode() {
        Optional<Brands> lastBrandOpt = brandsRepository.findLastCode();

        int nextNumber = 1;
        if (lastBrandOpt.isPresent()) {
            String lastCode = lastBrandOpt.get().getCode();
            try {
                String numberStr = lastCode.substring(3);
                nextNumber = Integer.parseInt(numberStr) + 1;
            } catch (NumberFormatException e) {
                // Hatalı format varsa, 1 ile başla
                nextNumber = 1;
            }
        }
        return "krm" + nextNumber;
    }


}
