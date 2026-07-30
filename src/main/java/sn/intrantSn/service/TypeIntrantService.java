package sn.intrantSn.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import sn.intrantSn.entity.TypeIntrant;

import java.util.List;

public interface TypeIntrantService {
    TypeIntrant creerTypeIntrant(TypeIntrant typeIntrant);
    Page<TypeIntrant> listerTypeIntrants(Pageable pageable);
}
