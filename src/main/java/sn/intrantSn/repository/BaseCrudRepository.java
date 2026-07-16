package sn.intrantSn.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BaseCrud <T,ID> extends JpaRepository<T,ID> {

}
