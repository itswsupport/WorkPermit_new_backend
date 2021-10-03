package com.ehs.app.dao;

import java.util.Optional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ehs.app.login.model.User;
import com.ehs.app.model.WorkPermitModel;


@Repository
public class EhsDao {
	
	@PersistenceContext
	EntityManager entityManager;

	public Object getPendingRequestList(int status, long emp_code) {
		CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
		CriteriaQuery<WorkPermitModel> criteriaQuery = criteriaBuilder.createQuery(WorkPermitModel.class);
 		Root<WorkPermitModel> root = criteriaQuery.from(WorkPermitModel.class);
 		CriteriaQuery<WorkPermitModel> select = criteriaQuery.select(root);	
// 		criteriaQuery.orderBy(criteriaBuilder.desc(root.get("id")));
 	
// 		Join<Payment, PaymentAction> joinAction = root.join("paymentActionList", JoinType.LEFT);
 		  Predicate predicateStatus = criteriaBuilder.equal(root.get("workPermitStatus"), status);
		  Predicate predicateEmpcode = criteriaBuilder.equal(root.get("regBy"), emp_code); 		
 		Predicate And = criteriaBuilder.and(predicateEmpcode,predicateStatus);
 		criteriaQuery.where(And);
 		TypedQuery<WorkPermitModel> typedQuery = entityManager.createQuery(select);
		return typedQuery.getResultList();
	}
	
	public Object getEmployeeList() {
		CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
		CriteriaQuery<User> criteriaQuery = criteriaBuilder.createQuery(User.class);
 		Root<User> root = criteriaQuery.from(User.class);
 		CriteriaQuery<User> select = criteriaQuery.multiselect(root.get("id"),root.get("employeeCode"), root.get("employeeFname"),
 				root.get("employeeMname"), root.get("employeeLname"));	
 	
 		TypedQuery<User> typedQuery = entityManager.createQuery(select);
		return typedQuery.getResultList();
	}


}
