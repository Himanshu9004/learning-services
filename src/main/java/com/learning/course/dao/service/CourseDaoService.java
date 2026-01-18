package com.learning.course.dao.service;

import com.learning.course.dao.entity.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseDaoService {
    @Autowired
    private MongoTemplate mongoTemplate;

    public List<Course> getCoursesByCategoryIds(List<String> categoryIds) {
        Query query = new Query();
        query.addCriteria(Criteria.where("categoryIds").in(categoryIds));
        return mongoTemplate.find(query, Course.class);
    }

    public List<Course> getCoursesBySubCategoryIds(List<String> subCategoryIds) {
        Query query = new Query();
        query.addCriteria(Criteria.where("subCategoryIds").in(subCategoryIds));
        return mongoTemplate.find(query, Course.class);
    }

    public List<Course> getCoursesByCategoryAndSubCategoryIds(List<String> categoryIds, List<String> subCategoryIds) {
        Query query = new Query();
        query.addCriteria(
            new Criteria().andOperator(
                Criteria.where("categoryIds").in(categoryIds),
                Criteria.where("subCategoryIds").in(subCategoryIds)
            )
        );
        return mongoTemplate.find(query, Course.class);
    }
}

