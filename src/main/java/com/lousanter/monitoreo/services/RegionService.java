package com.lousanter.monitoreo.services;

import com.lousanter.monitoreo.model.Region;
import com.lousanter.monitoreo.repository.RegionRepo;
import com.lousanter.monitoreo.services.VectorStore.VectorStoreService;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegionService extends VectorStoreService<Region> {

    @Autowired
    private RegionRepo regionRepo;

    public RegionService(VectorStore vectorStore) {
        super(vectorStore);
    }

    public Region save(Region region) {
        Region saved = regionRepo.save(region);
        deleteFromVectorStore(saved.getId());
        saveToVectorStore(saved);
        return saved;
    }

    public void delete(Integer id) {
        regionRepo.deleteById(id);
        deleteFromVectorStore(id);
    }

    public Region findById(Integer id) {
        return regionRepo.findById(id).orElse(null);
    }

    @Override
    protected String buildContent(Region region) {
        return String.format("""
            idRegion: %s
            Nombre: %s
        """, region.getId(), region.getNombre());
    }

    @Override
    protected String getTipo() {
        return "Region";
    }

    @Override
    protected Integer getId(Region region) {
        return region.getId();
    }

    public void indexarTodo() {
        List<Region> regiones = regionRepo.findAll();
        for (Region r : regiones) {
            saveToVectorStore(r);
        }
    }
}
