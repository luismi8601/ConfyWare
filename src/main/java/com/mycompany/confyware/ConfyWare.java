
//package com.mycompany.confyware;
//
//import com.mycompany.confyware.dao.CategoriaDAO;
//
//public class ConfyWare {
////CREAMOS CATEGORIA
//    public static void main(String[] args) {
//      CategoriaDAO dao = new CategoriaDAO();
//       dao.insertarCategoria("Pijamas Niños", "Pijamas para Niños");
//   }
//}
 //podemos craer las categorias que queramos.
//----------------------------------------------------------------------

//Modificamos una categoria ya existente, en este caso fue la categoria con id 3
//package com.mycompany.confyware;
//
//import com.mycompany.confyware.dao.CategoriaDAO;
//
//public class ConfyWare {
//
//    public static void main(String[] args) {
//
//        CategoriaDAO dao = new CategoriaDAO();
//
//        dao.actualizarCategoria(
//            3,
//            "Pijamas Mujer Premium",
//            "Pijamas premium para mujer"
//        );
//    }
//}
//------------------------------------------------------------------------

//probamos el metodo eliminar esta vez la categoria con el ID 4
//package com.mycompany.confyware;
//
//import com.mycompany.confyware.dao.CategoriaDAO;
//
//public class ConfyWare {
////LLAMOS EL METODO "eliminarCategoria" creado en CategoriaDAO
//    public static void main(String[] args) {
//
//        CategoriaDAO dao = new CategoriaDAO();
//
//        dao.eliminarCategoria(4); // ID de la categoria q queremos eliminar
//    }
//}
//-----------------------------------------------------------------------

//probamos el metodo Select listando las categorias que hay dentro de la tabla
package com.mycompany.confyware;

import com.mycompany.confyware.dao.CategoriaDAO;
import java.util.List;

public class ConfyWare {

    public static void main(String[] args) {

        CategoriaDAO dao = new CategoriaDAO();

        List<String> categorias = dao.listarCategorias();

        System.out.println("LISTA DE CATEGORIAS1:");
        for (String categoria : categorias) {
            System.out.println("- " + categoria);
        }
    }
}
