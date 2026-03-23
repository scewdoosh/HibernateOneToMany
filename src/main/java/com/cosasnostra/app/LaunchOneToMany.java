package com.cosasnostra.app;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.cosasnostra.model.AnswerTable;
import com.cosasnostra.model.QuestionTable;


public class LaunchOneToMany {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Configuration cf = new Configuration();
		cf.configure();
		SessionFactory sf = cf.buildSessionFactory();
		Session s = sf.openSession();
//		Transaction t = null;
//		QuestionTable q = new QuestionTable();
//		q.setId(1);
//		q.setQuestion("What is life?");
//		
//		AnswerTable a1 = new AnswerTable();
//		a1.setId(1);
//		a1.setQuestion(q);
//		a1.setAnswers("Life is a Race");
//		AnswerTable a2 = new AnswerTable();
//		a2.setId(2);
//		a2.setQuestion(q);
//		a2.setAnswers("Life is a Game");
//		List<AnswerTable> list = new ArrayList<>();
//		list.add(a1);
//		list.add(a2);
//		q.setAnswer(list);
		QuestionTable q = s.find(QuestionTable.class, 1);
		System.out.println(q);
		try {
//			t = s.beginTransaction();
//			s.persist(q);
//			t.commit();
		} catch (Exception e) {
			// TODO: handle exception
		}finally {
			s.close();
			sf.close();
		}
	}

}
