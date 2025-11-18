@RestController
@RequestMapping("/api/trabajo")

public class TrabajoController{
    @GetMapping
    public List<Trabajo> listarTrabajos(){
        return trabajoService.obtenerTodos();
    }

    @PostMapping
    public Trabajo crearTrabajo(@RequestBody Trabajo trabajo){
        return trabajoService.guardarTrabajo(trabajo);
    }
    
    @GetMapping("/{id}")
    public Trabajo obtenerTrabajo(@PathVariable Long id){
        return trabajoService.obtenerporId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminarTrabajo()
}