package io.ordermanagement.common.base;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface BaseService<T, ID> {
    
    T create(T entity);
    
    Page<T> findAll(Pageable pageable);
    
    Optional<T> findById(ID id);
    
    T update(ID id, T entity);
    
    void deleteById(ID id);
}