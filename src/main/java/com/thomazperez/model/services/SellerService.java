package com.thomazperez.model.services;

import java.util.List;

import com.thomazperez.model.dao.DaoFactory;
import com.thomazperez.model.dao.SellerDao;
import com.thomazperez.model.entities.Seller;

/**
 * SellerService
 */
public class SellerService {

  private SellerDao dao = DaoFactory.createSellerDao();

  public List<Seller> findAll() {
    return dao.findAll();
  }

  public void saveOrUpdate(Seller obj) {
    if (obj.getId() == null) {
      dao.insert(obj);
    } else {
      dao.update(obj);
    }
  }

  public void remove(Seller obj) {
    dao.deleteById(obj.getId());
  }
}
