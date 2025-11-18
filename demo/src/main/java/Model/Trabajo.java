@Entity
public class Trabajo{
    @Id
    @GeneratedValue(strategy= GeneratedType.IDENTITY)
    private long Id;

    private String nombre;
    private Date fecha;
    private String cargo;
    private String funciones;
    

}