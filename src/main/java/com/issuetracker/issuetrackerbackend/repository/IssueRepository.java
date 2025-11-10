package com.issuetracker.issuetrackerbackend.repository;

import com.issuetracker.issuetrackerbackend.model.Issue;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IssueRepository extends JpaRepository<Issue, Long> {
}
