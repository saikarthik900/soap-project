package com.emergency.incidentservice;
import java.util.List; import org.springframework.stereotype.Service;
@Service public class IncidentService { private final IncidentRepository repository; public IncidentService(IncidentRepository repository){this.repository=repository;}
public List<Incident> findAll(){return repository.findAll();} public Incident findById(Long id){return repository.findById(id).orElseThrow(()->new jakarta.persistence.EntityNotFoundException("Incident not found: "+id));} public Incident save(Incident item){return repository.save(item);} public void delete(Long id){if(!repository.existsById(id)) throw new jakarta.persistence.EntityNotFoundException("Incident not found: "+id); repository.deleteById(id);}
}