package sn.intrantSn.service;

import sn.intrantSn.entity.dto.RapportGeneralDto;
import sn.intrantSn.entity.dto.RapportHangarDto;
import sn.intrantSn.entity.dto.RapportRegionDto;

public interface RapportService {
    RapportHangarDto genererRapportHangar(Long hangarId);
    RapportRegionDto genererRapportRegion(String region);
    RapportGeneralDto genererRapportGeneral();
}
