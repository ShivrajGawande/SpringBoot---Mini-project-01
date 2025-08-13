package com.shivraj.factory;

import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.shivraj.dao.IStudentDAO;
import com.shivraj.dao.StudentMySQLDAO;
import com.shivraj.dao.StudentOracleDAO;

@Component("factory")
public class DAOFactory implements FactoryBean<IStudentDAO> {

    @Autowired
    private StudentMySQLDAO mysqlDAO;

    @Autowired
    private StudentOracleDAO oracleDAO;

    @Value("${select.daoType}")
    private String daoType;

    @Override

    public IStudentDAO getObject() {
        return daoType.trim().equalsIgnoreCase("mysql") ? mysqlDAO : oracleDAO;
    }

    @Override
    public Class<?> getObjectType() {
        return IStudentDAO.class;
    }
}
