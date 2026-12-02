package model;

public class Teste {
    public static void main(String[] args) {
        TimeDAO timeDao = new TimeDAO();
        
        // 1. Inserir um novo time
        timeDao.inserir("Flamengo", "Rio de Janeiro");
        
        // 2. Listar os times cadastrados
        timeDao.listarTimes();
        
        // 3. Atualizar um time (ex: ID 1)
        // timeDao.atualizar(1, "Vasco", "Rio de Janeiro");
        
        // 4. Excluir um time (ex: ID 1)
        // timeDao.excluir(1);
    }
}