package com.lms.service;

import com.lms.entity.Category;
import com.lms.entity.CategoryRequest;
import com.lms.entity.User;
import com.lms.exceptions.CategoryRequestNotFoundException;
import com.lms.exceptions.UserNotFoundException;
import com.lms.repository.CategoryRepository;
import com.lms.repository.CategoryRequestRepository;
import com.lms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryRequestServiceImpl implements CategoryRequestService{
    private final CategoryRequestRepository categoryRequestRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final NotificationService notificationService;

    @Override
    public CategoryRequest submitRequest(String categoryName, Long userId) {
        Optional<User> optional=userRepository.findById(userId);
        if(optional.isEmpty()){
            throw new UserNotFoundException();
        }

        CategoryRequest request=new CategoryRequest();
        request.setCategoryName(categoryName);
        request.setUser(optional.get());
        return categoryRequestRepository.save(request);
    }

    @Override
    public List<CategoryRequest> getAllRequests() {
        return categoryRequestRepository.findAll();
    }

    @Override
    public List<CategoryRequest> getAllPendingRequests() {
        return categoryRequestRepository.findByStatus(CategoryRequest.Status.PENDING);
    }

    @Override
    public List<CategoryRequest> getPendingRequestsByUser(Long userId) {
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isEmpty()) {
            throw new UserNotFoundException();
        }
        return categoryRequestRepository.findByUserAndStatus(optionalUser.get(), CategoryRequest.Status.PENDING);
    }

    @Override
    public CategoryRequest updateRequestStatus(Long id, String status) {
        Optional<CategoryRequest> optional=categoryRequestRepository.findById(id);
        if(optional.isEmpty()){
            throw new CategoryRequestNotFoundException();
        }
        CategoryRequest request=optional.get();

        CategoryRequest.Status newStatus = CategoryRequest.Status.valueOf(status.toUpperCase());
        request.setStatus(newStatus);
        categoryRequestRepository.save(request);

        String message;
        if(newStatus==CategoryRequest.Status.APPROVED){
            Category category=new Category();
            category.setName(request.getCategoryName());
            categoryRepository.save(category);

            message = "Your category request '" + request.getCategoryName() + "' has been APPROVED!";
        }
        else{
            message = "Your category request '" + request.getCategoryName() + "' has been REJECTED!";
        }

        notificationService.sendNotification(request.getUser().getId(),message);
        return request;
    }
}
