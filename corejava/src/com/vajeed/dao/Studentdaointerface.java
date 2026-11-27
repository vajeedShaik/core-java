package com.vajeed.dao;

import com.vajeed.model.Login;
import com.vajeed.model.Studentmodel;

public interface Studentdaointerface {
   public  String insertstudent(Studentmodel s);
   public String getstudent(Login ls);
}
