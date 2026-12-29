package com.thomazperez.model.services;

import java.util.List;

import com.thomazperez.model.dao.DaoFactory;
import com.thomazperez.model.dao.DepartmentDao;
import com.thomazperez.model.entities.Department;

/**
 * DepartmentService
 */
public class DepartmentService {

  private DepartmentDao dao = DaoFactory.createDepartmentDao();

  public List<Department> findAll() {
    return dao.findAll();
  }
}
