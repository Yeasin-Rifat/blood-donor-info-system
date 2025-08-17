package BDIS_Server.Service;


import BDIS_Server.Model.Donor;

import java.util.List;

public interface DonorService {

    Donor create(Donor donor);
    Donor update(Donor donor);
    List<Donor> getAll();
    Donor getById(Integer id);
    Donor delete(Integer id);
}
