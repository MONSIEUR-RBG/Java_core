package org.eyram;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class GenericClass<T> {
    private T element;
    static void main() {

        GenericClass <Integer> genericClass = new GenericClass<>(12); //element sera ici un integer
        IO.println(genericClass.getElement());
        GenericClass<String> stringGenericClass= new GenericClass<>("mon Nom"); // element sera ici une chaine de charactère
        IO.println(stringGenericClass.getElement());

    }
}
