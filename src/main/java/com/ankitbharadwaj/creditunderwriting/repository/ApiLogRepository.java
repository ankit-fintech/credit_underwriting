package com.ankitbharadwaj.creditunderwriting.repository;

import com.ankitbharadwaj.creditunderwriting.entity.ApiLogs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApiLogRepository extends JpaRepository<ApiLogs,Long> { }
