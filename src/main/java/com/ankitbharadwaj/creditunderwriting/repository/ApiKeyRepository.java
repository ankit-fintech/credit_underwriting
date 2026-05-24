package com.ankitbharadwaj.creditunderwriting.repository;

import com.ankitbharadwaj.creditunderwriting.entity.ApiKeys;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApiKeyRepository extends JpaRepository<ApiKeys,String>{
}
