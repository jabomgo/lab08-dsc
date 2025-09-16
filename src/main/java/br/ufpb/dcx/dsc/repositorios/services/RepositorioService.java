package br.ufpb.dcx.dsc.repositorios.services;

import br.ufpb.dcx.dsc.repositorios.exceptions.generics.NotFoundException;
import br.ufpb.dcx.dsc.repositorios.models.Organizacao;
import br.ufpb.dcx.dsc.repositorios.models.Repositorio;
import br.ufpb.dcx.dsc.repositorios.repository.OrganizacaoRepository;
import br.ufpb.dcx.dsc.repositorios.repository.RepositorioRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RepositorioService {

    private RepositorioRepository repositorioRepository;
    private OrganizacaoRepository organizacaoRepository;
    RepositorioService(RepositorioRepository repositorioRepository, OrganizacaoRepository organizacaoRepository){
        this.repositorioRepository=repositorioRepository;
        this.organizacaoRepository = organizacaoRepository;
    }
    public Repositorio getRepositorio(Long id){
        return repositorioRepository.getReferenceById(id);
    }

    public List<Repositorio> listRepositorios() {
        return repositorioRepository.findAll();
    }

    public Repositorio saveRepositorio(Repositorio r, Long orgId) {
        Organizacao organizacao = organizacaoRepository.findById(orgId).orElseThrow(() -> new NotFoundException("Organizacao "+orgId+" nao encontrada"));
        return repositorioRepository.save(r);
    }

    public void deleteRepositorio(Long id) {
        repositorioRepository.deleteById(id);
    }

    public Repositorio updateRepositorio(Long id, Repositorio rUpdated) {
        Repositorio toUpdate = repositorioRepository.findById(id).orElseThrow(() -> new NotFoundException("Repositorio: '"+id+"' nao encontrada"));
        toUpdate.setIsPrivate(rUpdated.getIsPrivate());
        toUpdate.setNome(rUpdated.getNome());
        return repositorioRepository.save(toUpdate);
    }
}
