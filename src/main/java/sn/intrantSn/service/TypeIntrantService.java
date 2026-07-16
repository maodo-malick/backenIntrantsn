package sn.intrantSn.service;

import sn.intrantSn.entity.TypeIntrant;

import java.util.List;

public interface TypeIntrantService {
    TypeIntrant creerTypeIntrant(TypeIntrant typeIntrant);
    List<TypeIntrant> listerTypeIntrants();
}
