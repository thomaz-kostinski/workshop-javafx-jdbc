package com.thomazperez.model.dao;

import com.thomazperez.db.DB;
import com.thomazperez.model.dao.impl.DepartmentDaoJDBC;
import com.thomazperez.model.dao.impl.SellerDaoJDBC;

public class DaoFactory {

  public static SellerDao createSellerDao() {
    return new SellerDaoJDBC(DB.getConnection());
  }

  public static DepartmentDao createDepartmentDao() {
    return new DepartmentDaoJDBC(DB.getConnection());
  }
}
