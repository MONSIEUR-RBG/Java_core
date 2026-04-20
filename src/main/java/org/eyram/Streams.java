package org.eyram;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class Streams {

    static void main() {
        List<Human> humanList = List.of( //ou Arrays.asList() déprécié
                //Sans le @Builder de Lombok
                new Human("dupond", "Pierre", List.of("Jean", "thomas"), 25, new Date(), 5655446687744L), //List.of() actuellement plus apprécié
                new Human("Mars ", "Benoit", Arrays.asList("Marc"), 45, new Date(), 56554652687744L),
                new Human("Camille", "Ferrera", Arrays.asList("Jordane"), 52, new Date(), 5655446687744L),
                new Human("Christine", "Cardine", Arrays.asList("Helena", "Angelica"), 17, new Date(), 5655446687744L)
        );
//Utilisation de .anyMatch()
        if (humanList.stream().anyMatch(humain -> humain.getAge() >= 30)) //Pour faire une vérification , renvoie un boolean
            IO.println("IL y a bien un humain agé de plus de trente ans ");

//Utilisation de .filter() de la méthode Stream
        List<Human> humanList1 = humanList.stream().filter(human -> human.getAge() >= 30)
                .collect(Collectors.toList()); //Possible parce que .filter() renvoie lui même un Stream
        IO.println(humanList1);


        //Utilisation de .map de la méthode stream()
        List<Long> filteredList = humanList.stream()
                .filter(h -> h.getAge() >= 30)  //Filtrer par rapport a l'âge (retourne un stream)
                .map(h -> h.getSocialNumber()) //Ensuite récupérer le numéroSocial des humain de la liste filtrée (retourne aussi un stream)
                .collect(Collectors.toList()); // Et le convertir finalement en une collection (Retourne une Collection())
        IO.println(filteredList);

        //Utilisation de .flatMap
        List<String> otherNamesList = humanList.stream()
                .filter(h -> h.getAge() >= 30)  //Filtrer par rapport a l'âge (retourne un stream)
                .flatMap(h -> h.getOtherLastNames().stream()) //Ensuite pour recupérer les autres prénoms d'une personne(c'est une liste qu'il faut convertir en stream)
                .collect(Collectors.toList()); // Et le convertir finalement en une collection (Retourne une Collection()) , le .collect() ne s'applique que sur les stream
        IO.println(filteredList);

//        //Autres exemples
//      Le   .count()
//       Le         .distinct()
//  Le .findFirst()
    }

    @Data
    @AllArgsConstructor
    public static class Human {
        private String name;
        private String lastName;
        private List<String> otherLastNames ;
        private Integer age;
        private Date birthDate ;
        private Long socialNumber;
    }
}
