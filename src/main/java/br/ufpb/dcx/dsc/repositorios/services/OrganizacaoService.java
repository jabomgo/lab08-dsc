package br.ufpb.dcx.dsc.repositorios.services;

import br.ufpb.dcx.dsc.repositorios.exceptions.generics.NotFoundException;
import br.ufpb.dcx.dsc.repositorios.models.Organizacao;
import br.ufpb.dcx.dsc.repositorios.models.User;
import br.ufpb.dcx.dsc.repositorios.repository.OrganizacaoRepository;
import br.ufpb.dcx.dsc.repositorios.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrganizacaoService {
    private OrganizacaoRepository organizacaoRepository;
    private UserRepository userRepository;
    public OrganizacaoService( UserRepository userRepository, OrganizacaoRepository organizacaoRepository){
        this.organizacaoRepository = organizacaoRepository;
        this.userRepository = userRepository;
    }

    public List<Organizacao> listOrganizacoes() {
        return organizacaoRepository.findAll();
    }
    public Organizacao getOrganizacao(Long orgId) {
        return organizacaoRepository.findById(orgId).orElseThrow(() -> new NotFoundException("Organizaçao '"+ orgId + "' nao encontrada"));
    }

    public Organizacao createOrganizacao(Organizacao org, Long userId){
        User user = userRepository.findById(userId).orElseThrow(()->new NotFoundException("Usuario '"+userId+"' nao encontrado"));

        Organizacao organizacao = organizacaoRepository.save(org);
        user.getOrganizacaos().add(org);
        userRepository.save(user);
        return organizacao;
    }

    public Organizacao updateOrganizacao(Long orgId, Organizacao o) {
        Organizacao organizacao = organizacaoRepository.findById(orgId).orElseThrow(() -> new NotFoundException("Organizacao '" + orgId+ "' nao encontrada"));
        organizacao.setNome(o.getNome());
        return organizacaoRepository.save(organizacao);
    }

    public void deleteOrganizacao(Long orgId) {
        Organizacao org = organizacaoRepository.findById(orgId).orElseThrow(() -> new NotFoundException("Organizacao '" + orgId + "' nao encontrada"));

        org.getUsers().stream().forEach(user -> {
            user.getOrganizacaos().remove(org);
            userRepository.save(user);
        });
        org.getUsers().removeAll(org.getUsers());
        organizacaoRepository.delete(org);
    }
}
