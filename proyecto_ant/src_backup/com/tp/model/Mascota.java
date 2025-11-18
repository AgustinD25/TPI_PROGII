package com.tp.model;
import java.time.LocalDate;

public class Mascota {
  private Integer id;
  private String nombre;
  private String especie;
  private String raza;
  private LocalDate fechaNacimiento;
  private Character sexo;

  public Mascota() {}

  public Mascota(Integer id, String nombre, String especie, String raza, LocalDate fechaNacimiento, Character sexo) {
    this.id = id;
    this.nombre = nombre;
    this.especie = especie;
    this.raza = raza;
    this.fechaNacimiento = fechaNacimiento;
    this.sexo = sexo;
  }

  public Integer getId() { return id; }
  public void setId(Integer id) { this.id = id; }
  public String getNombre() { return nombre; }
  public void setNombre(String nombre) { this.nombre = nombre; }
  public String getEspecie() { return especie; }
  public void setEspecie(String especie) { this.especie = especie; }
  public String getRaza() { return raza; }
  public void setRaza(String raza) { this.raza = raza; }
  public LocalDate getFechaNacimiento() { return fechaNacimiento; }
  public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
  public Character getSexo() { return sexo; }
  public void setSexo(Character sexo) { this.sexo = sexo; }
}
