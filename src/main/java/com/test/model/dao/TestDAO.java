package com.test.model.dao;

import com.test.model.Test;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TestDAO extends ListCrudRepository<Test, Long> {

}
