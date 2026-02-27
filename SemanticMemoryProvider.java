//*
// He aplicado el patrón Abstract Factory para crear una estructura que 
// gestiona dominios de memoria. La fábrica abstracta define qué elementos
//  debe tener un dominio, y las fábricas concretas se encargan de entregar
//  los objetos específicos osea productos que pertenecen a esa misma familia, 
// asegurando que el sistema sea escalable y semánticamente correcto*/


// Producto Abstracto A: Un concepto de objeto
interface Concept {
    String getMeaning();
}

// Producto Abstracto B: Una relación lógica
interface Relationship {
    String getLogic();
}

// Interfaz de la Fábrica Abstracta
interface SemanticDomainFactory {
    Concept createConcept();
    Relationship createRelationship();
}

// --- DOMINIO BIOLÓGICO ---
class BiologyFactory implements SemanticDomainFactory {
    public Concept createConcept() { return new BiologyConcept(); }
    public Relationship createRelationship() { return new BiologyRelationship(); }
}

class BiologyConcept implements Concept {
    public String getMeaning() { return "Célula (Unidad mínima de vida)"; }
}

class BiologyRelationship implements Relationship {
    public String getLogic() { return "Evolución (Adaptación al medio)"; }
}

// --- DOMINIO TECNOLÓGICO ---
class TechnologyFactory implements SemanticDomainFactory {
    public Concept createConcept() { return new TechnologyConcept(); }
    public Relationship createRelationship() { return new TechnologyRelationship(); }
}

class TechnologyConcept implements Concept {
    public String getMeaning() { return "Microchip (Unidad de procesamiento)"; }
}

class TechnologyRelationship implements Relationship {
    public String getLogic() { return "Compatibilidad (Integración de sistemas)"; }
}

// Clase Principal
public class SemanticMemoryProvider {
    public static void main(String[] args) {
        // Iniciamos con el dominio biológico
        SemanticDomainFactory memory = new BiologyFactory();
        Concept conceptObj = memory.createConcept();
        Relationship relationObj = memory.createRelationship();
        
        System.out.println("Dominio biológico:");
        System.out.println(" Concepto: " + conceptObj.getMeaning());
        System.out.println(" Relación: " + relationObj.getLogic());

        // Cambiamos a la familia de productos tecnológicos
        System.out.println("\nCambiando a dominio tecnológico...");
        memory = new TechnologyFactory();
        conceptObj = memory.createConcept();
        relationObj = memory.createRelationship();
        
        System.out.println(" Concepto: " + conceptObj.getMeaning());
        System.out.println(" Relación: " + relationObj.getLogic());
    }
}