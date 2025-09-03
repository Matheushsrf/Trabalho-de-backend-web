package com.example.demorest.model;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Contato {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String Tarefa;
	private String Data;
	private String Responsavel;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTarefa() {
		return Tarefa;
	}
	public void setTarefa(String Tarefa) {
		this.Tarefa = Tarefa;
	}
	public String getData() {
		return Data;
	}
	public void setData(String Data) {
		this.Data = Data;
	}
	public String getResponsavel() {
		return Responsavel;
	}
	public void setResponsavel(String Responsavel) {
		this.Responsavel = Responsavel;
	}
	@Override
	public String toString() {
		return "Contato [id=" + id + ", Tarefa=" + Tarefa + ", Data=" + Data + ", Responsavel=" + Responsavel + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(id, Data, Tarefa, Responsavel);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Contato other = (Contato) obj;
		return Objects.equals(Data, other.Data) && Objects.equals(Responsavel, other.Responsavel) && Objects.equals(id, other.id)
				&& Objects.equals(Tarefa, other.Tarefa);
	}
}
