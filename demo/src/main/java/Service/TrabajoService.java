@Service
public class TrabajoService{
    @Autowired
    private TrabajoRepository trabajoRepository;

    public List<Trabajo> obtenerTodos(){
        return trabajoRepository.findAll();
    } 

    public Trabajo guardarTrabajo(Trabajo trabajo){
        return trabajoRepository.save(trabajo);
    }

    public Trabajo obtenerporId(Long id){
        return trabajoRepository.findById(id).orElse(null);
    }

    @DeleteMapping
    public void eliminarTrabajo(@PathVariable Long id){
        trabajoService.eliminarTrabajo(id);
    }
}