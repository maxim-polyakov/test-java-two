package com.test.service;

import com.test.api.model.RulesDto;
import com.test.model.Test;
import com.test.model.dao.TestDAO;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.*;
import java.util.ArrayList;
import java.util.List;
/**
 * Service for handling order actions.
 */
@Service
@AllArgsConstructor
public class TestService {

    private final TestDAO testDAO;


    public List<Test> getTests() { return testDAO.findAll();}

    @Transactional
    public boolean createTest(RulesDto rulesDto) {
        return true;
    }




}