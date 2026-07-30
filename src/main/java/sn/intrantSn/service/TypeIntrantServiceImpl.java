package sn.intrantSn.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import sn.intrantSn.entity.TypeIntrant;
import sn.intrantSn.repository.TypeIntrantRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TypeIntrantServiceImpl  implements TypeIntrantService{
    private final TypeIntrantRepository typeIntrantRepository;
    @Override
    public TypeIntrant creerTypeIntrant(TypeIntrant typeIntrant) {
        typeIntrantRepository.save(typeIntrant);
        return typeIntrant;
    }

    @Override
    public Page<TypeIntrant> listerTypeIntrants(Pageable pageable) {
        return typeIntrantRepository.findAll(pageable);
    }
}
