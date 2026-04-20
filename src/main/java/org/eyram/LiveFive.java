package org.eyram;

import java.util.*;

public class LiveFive {

   public  static void main(String[] args) {
//        List<String> studentNames = new ArrayList<>();
//       studentNames.add("abel");
//       IO.println("La liste est-elle vide ?"+ studentNames.isEmpty());
//       List<Integer> numbers = new ArrayList<>();
//       numbers.add(5);
//       numbers.add(3);
//       numbers.add(4);
//       numbers.add(9);
//if(numbers.contains(12))
//    System.out.println("la liste contient bien l'élément ");
//// pour les set, un set a la différence des List n'acceptent pas de doublons
//       Set<String> nouvelleList = new HashSet<>();
//       nouvelleList.add("myName");
//       nouvelleList.add("il");
//       nouvelleList.add("seNomme");
//       nouvelleList.add("myName"); //sera carrément ignoré car il est un doublon
//
//       IO.println(nouvelleList.toString());

//Les map
       Map<String, Integer> stringIntegerMap = new HashMap<>();
       stringIntegerMap.put("Assia", 20);
       stringIntegerMap.put("JirAws", 2);

      IO.println(stringIntegerMap.containsKey("Assia")); //Retourne un boolean

      stringIntegerMap.remove("Assia"); //ceci supprime aussi la note de l'etudiante Assia
       IO.println(stringIntegerMap);

stringIntegerMap.remove(2); //ceci ne supprime pas par contre Jiraws
   }

}
