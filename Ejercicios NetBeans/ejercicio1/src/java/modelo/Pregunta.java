/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author bacia
 */
public class Pregunta {
    
    
    String pregunta ;
    String option1;
    String option2;
    String option3;
    String answer;

    public Pregunta() {
        this.pregunta = "Realiza la siguiente suma 23 + 2";
        this.option1  = "27";
        this.option2 = "25";
        this.option3  = "30";
        this.answer  = "25";
    }

    public String getPregunta() {
        return pregunta;
    }

    public void setPregunta(String pregunta) {
        this.pregunta = pregunta;
    }

    public String getOption1() {
        return option1;
    }

    public void setOption1(String option1) {
        this.option1 = option1;
    }

    public String getOption2() {
        return option2;
    }

    public void setOption2(String option2) {
        this.option2 = option2;
    }

    public String getOption3() {
        return option3;
    }

    public void setOption3(String option3) {
        this.option3 = option3;
    }
    
    
    
    
}
