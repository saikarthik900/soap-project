package com.emergency.resourceservice;
import java.util.List; import org.springframework.stereotype.Service;
@Service public class ResourceService { private final ResourceRepository repository; public ResourceService(ResourceRepository repository){this.repository=repository;}
public List<Resource> findAll(){return repository.findAll();} public Resource findById(Long id){return repository.findById(id).orElseThrow(()->new jakarta.persistence.EntityNotFoundException("Resource not found: "+id));} public Resource save(Resource item){return repository.save(item);} public void delete(Long id){if(!repository.existsById(id)) throw new jakarta.persistence.EntityNotFoundException("Resource not found: "+id); repository.deleteById(id);}
}