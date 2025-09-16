package br.ufpb.dcx.dsc.repositorios.exceptions.generics;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
