package com.lms.service;

import com.lms.entity.Category;
import com.lms.entity.Subcategory;
import com.lms.entity.SubcategoryRequest;
import com.lms.entity.User;
import com.lms.exceptions.CategoryNotFoundException;
import com.lms.exceptions.SubcategoryRequestNotFoundException;
import com.lms.exceptions.UserNotFoundException;
import com.lms.repository.CategoryRepository;
import com.lms.repository.SubCategoryRepository;
import com.lms.repository.SubcategoryRequestRepository;
import com.lms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SubcategoryRequestServiceImpl implements SubcategoryRequestService{
    private final SubcategoryRequestRepository subcategoryRequestRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final SubCategoryRepository subCategoryRepository;
    private final NotificationService notificationService;

    @Override
    public SubcategoryRequest submitRequest(String subcategoryName, int categoryId, Long userId) {
        Optional<User> userOptional=userRepository.findById(userId);
        if(userOptional.isEmpty()){
            throw new UserNotFoundException();
        }
        Optional<Category> categoryOptional=categoryRepository.findById(categoryId);
        if(categoryOptional.isEmpty()){
            throw new CategoryNotFoundException();
        }


        SubcategoryRequest request=new SubcategoryRequest();
        request.setSubcategoryName(subcategoryName);
        request.setUser(userOptional.get());
        request.setCategory(categoryOptional.get());

        return subcategoryRequestRepository.save(request);
    }

    @Override
    public List<SubcategoryRequest> getALlRequests() {
        return subcategoryRequestRepository.findAll();
    }

    @Override
    public List<SubcategoryRequest> getAllPendingRequests() {
        return subcategoryRequestRepository.findByStatus(SubcategoryRequest.Status.PENDING);
    }

    @Override
    public List<SubcategoryRequest> getPendingRequestsByUser(Long userId) {
        Optional<User> userOptional = userRepository.findById(userId);
        if (userOptional.isEmpty()) {
            throw new UserNotFoundException();
        }
        return subcategoryRequestRepository.findByUserAndStatus(userOptional.get(), SubcategoryRequest.Status.PENDING);
    }

    @Override
    public SubcategoryRequest updateRequestStatus(Long id, String status) {
        Optional<SubcategoryRequest> optional=subcategoryRequestRepository.findById(id);
        if(optional.isEmpty()){
            throw new SubcategoryRequestNotFoundException();
        }
        SubcategoryRequest request=optional.get();

        SubcategoryRequest.Status newStatus= SubcategoryRequest.Status.valueOf(status.toUpperCase());
        request.setStatus(newStatus);
        subcategoryRequestRepository.save(request);

        String message;
        if(newStatus== SubcategoryRequest.Status.APPROVED){
            Subcategory subcategory=new Subcategory();
            subcategory.setName(request.getSubcategoryName());
            subcategory.setCategory(request.getCategory());
            subCategoryRepository.save(subcategory);

            message = "Your subcategory request '" + request.getSubcategoryName() + "' has been APPROVED!";
        }else{
            message = "Your subcategory request '" + request.getSubcategoryName() + "' has been REJECTED!";
        }

        notificationService.sendNotification(request.getUser().getId(),message);
        return request;
    }
}
