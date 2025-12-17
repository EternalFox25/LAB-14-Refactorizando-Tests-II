package com.lab12;
import java.util.ArrayList;
import java.util.Scanner;

import com.lab12.models.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);//Creamos el scanner
        int cantidadCursos = 0, contador = 0;//Creamos los contadores necesarios
        String scanType, scanTitle, scanProfessor, scanPlataform = "";//Creamos los objetos que crearan contendrán lo que captura el scanner de tipo String
        int scanDuration, scanRoom, scanMaxQuota = 0;//Creamos los objetos que crearan contendrán lo que captura el scanner de tipo int

        ArrayList<OnlineCourse> arrayOnlineCourse = new ArrayList<>();//creamos el ArrayList que contendrán los cursos online
        ArrayList<OnSiteCourse> arrayOnSiteCourse = new ArrayList<>();//creamos el ArrayList que contendrán los cursos on site
       
        System.err.println("Ingrese la cantidad de cursos a registrar: ");//Pregunte cuántos cursos desea registrar el usuario
        cantidadCursos = scan.nextInt();//usamos el scanner para saber cuantos cursos quiere escribir el usuario
        if(cantidadCursos < 1){//verificamos que la cantidad de cursos sea +
            System.err.println("Elija un valor positivo");//le decimos al usuario porque no puede seguir con el programa
        }//end if
        while (contador<cantidadCursos) {//mientras el contador sea menor a la cantidad de cursos que eligió el usuario se ejecutara el código
            System.err.println("Curso #"+ (contador+1));//imprimimos el contador +1 porque el contador empieza en 0, y queremos que empiece en 1
            System.err.print("Type: ");
            scan.nextLine();//como el scan anterior fue de tipo .nextInt nos da problemas porque registra un \n asi que usamos este de "buffer"
            scanType = scan.nextLine();//guardamos el que tipo de curso es (online o on site)
            if (scanType.equals("Online")) {//si es de tipo online
                System.err.print("Title: ");
                scan.nextLine();//acá no sé porque me da error si no lo pongo, pero por eso esta. Supongo que es por el mismo motivo que da problemas en la linea 24
                scanTitle = scan.nextLine();//guardamos el nombre del curso
                
                System.err.print("Duration(hs): ");
                scanDuration = scan.nextInt();//guardamos la duración del curso (en horas)
                if (scanDuration < 1) {//verificamos que la duración es +
                    System.err.println("Duration no valido");//le decimos al usuario porque no puede seguir con el programa
                    break;
                }//end if
                System.err.print("Professor: ");
                scan.nextLine();//igual que en la linea 24, es de "buffer" después del .nextInt()
                scanProfessor = scan.nextLine();//guardamos el nombre del prof
                
                System.err.print("Plataform: ");
                scanPlataform = scan.next();//guardamos el nombre de la plataforma... Creo que debería de ser un nextLine, creo que ahora mismo solo está registrando una palabra

                if (scanProfessor.equals("")) {//verificamos si el nombre del prof se dejo vacío
                    arrayOnlineCourse.add(new OnlineCourse(scanTitle,scanDuration , scanPlataform ));//si esta vacío se genera el objeto con el constructor sin el profe
                }else{
                    arrayOnlineCourse.add(new OnlineCourse(scanTitle,scanDuration ,scanProfessor , scanPlataform ));//si sabemos el nombre se genera el objeto con el constructor con el profe
                }//end ifelse
                
            }if (scanType.equals("On Site")) {//si el curso es On Site
                System.err.print("Title: ");
                scan.nextLine();//acá no sé porque me da error si no lo pongo, pero por eso esta. Supongo que es por el mismo motivo que da problemas en la linea 24
                scanTitle = scan.nextLine();//guardamos el nombre del curso
                
                System.err.print("Duration(hs): ");
                scanDuration = scan.nextInt();//guardamos la duración del curso (en horas)
                if (scanDuration < 1) {//verificamos que la duración es +
                    System.err.println("Duration no valido");//le decimos al usuario porque no puede seguir con el programa
                    break;
                }//end if
                System.err.print("Professor: ");
                scan.nextLine();//igual que en la linea 24, es de "buffer" después del .nextInt()
                scanProfessor = scan.nextLine();//guardamos el nombre del prof
                
                System.err.print("Room: ");
                scanRoom = scan.nextInt();//guardamos el numero del room

                System.err.print("Quota: ");
                scanMaxQuota = scan.nextInt();//guardamos el numero max de personas
                if(scanMaxQuota < 1){//verificamos que es +
                    System.err.println("Quota no valido");//le decimos al usuario porque no puede seguir con el programa
                    break;
                }//end if

                if (scanProfessor.equals("")) {//verificamos si el nombre del prof se dejo vacío
                    arrayOnSiteCourse.add(new OnSiteCourse(scanTitle,scanDuration, scanRoom, scanMaxQuota));//si esta vacío se genera el objeto sin el profe
                }else{
                    arrayOnSiteCourse.add(new OnSiteCourse(scanTitle,scanDuration ,scanProfessor , scanRoom, scanMaxQuota ));//si sabemos el nombre se genera el objeto con el constructor con el profe
                }//end if else
                
            }
            contador++;
        }
        //print los cursos
        System.err.println("--- Información de cursos registrados ---");
        for (OnlineCourse onlineCourse : arrayOnlineCourse) {//recorremos el OnlineCourse con un for each
            System.err.println(onlineCourse.showInformation());//llamamos el showInformation() para cada elemento dentro de OnlineCourse
        }//end for each
        for (OnSiteCourse onSiteCourse : arrayOnSiteCourse) {//recorremos el OnSiteCourse con un for each
            System.err.println(onSiteCourse.showInformation());//llamamos el showInformation() para cada elemento dentro de OnSiteCourse
        }//end for each
        
        scan.close();//cerramos el scanner
    }//end void main
}//END MAIN