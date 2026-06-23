package com.mentorbridge.mentor.user;

import org.springframework.data.jpa.domain.Specification;

public class MentorProfileSpecifications {

    public static Specification<MentorProfile> isApproved() {
        return (root, query, cb) -> cb.equal(root.get("status"), MentorStatus.APPROVED);
    }

    public static Specification<MentorProfile> hasJobTitle() {
        return (root, query, cb) -> cb.isNotNull(root.get("jobTitle"));
    }

    public static Specification<MentorProfile> search(String search) {
        return (root, query, cb) -> {
            if (search == null || search.isBlank()) {
                return cb.conjunction();
            }
            var userJoin = root.join("user");
            String pattern = "%" + search.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(userJoin.get("name")), pattern),
                    cb.like(cb.lower(root.get("jobTitle")), pattern)
            );
        };
    }

    public static Specification<MentorProfile> fieldEquals(String field) {
        return (root, query, cb) -> {
            if (field == null || field.isBlank()) {
                return cb.conjunction();
            }
            return cb.equal(root.get("field"), field);
        };
    }

    public static Specification<MentorProfile> companyEquals(String company) {
        return (root, query, cb) -> {
            if (company == null || company.isBlank()) {
                return cb.conjunction();
            }
            return cb.equal(root.get("company"), company);
        };
    }

    public static Specification<MentorProfile> minExperience(Integer minExp) {
        return (root, query, cb) -> {
            if (minExp == null) {
                return cb.conjunction();
            }
            return cb.greaterThanOrEqualTo(root.get("experienceYears"), minExp);
        };
    }

    public static Specification<MentorProfile> maxExperience(Integer maxExp) {
        return (root, query, cb) -> {
            if (maxExp == null) {
                return cb.conjunction();
            }
            return cb.lessThanOrEqualTo(root.get("experienceYears"), maxExp);
        };
    }
}
