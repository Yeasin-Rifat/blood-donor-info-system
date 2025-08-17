package BDIS_Server.Controller;


import BDIS_Server.Model.Donor;
import BDIS_Server.Service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("donor")
public class DonorController {
    @Autowired
    private DonorService donorService;

    @PostMapping
    public Donor createData(@RequestBody Donor donor){
        return donorService.create(donor);
    }

    @PutMapping()
    public Donor updateData(@RequestBody Donor donor){
        return donorService.update(donor);
    }

    @DeleteMapping("/{id}")
    public Donor deleteData(@PathVariable Integer id){
        return donorService.delete(id);
    }

    @GetMapping
    public List<Donor> findAll(){
        return donorService.getAll();
    }

    @GetMapping("/{id}")
    public Donor getByIdData(@PathVariable Integer id){
        return donorService.getById(id);
    }


}
