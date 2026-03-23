package com.cosasnostra.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class AnswerTable {
	@Id
	@Column(name = "answer_id")
	private Integer id;
	
	private String answer;
	@ManyToOne(cascade = CascadeType.ALL)
	private QuestionTable question;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getAnswers() {
		return answer;
	}
	public void setAnswers(String answer) {
		this.answer = answer;
	}
	public QuestionTable getQuestion() {
		return question;
	}
	public void setQuestion(QuestionTable question) {
		this.question = question;
	}
	@Override
	public String toString() {
	    return "AnswerTable [id=" + id + ", answer=" + answer + "]";
	}
	
	
}
