public class Exemplo1BuscaBinaria {
    public class BuscaLinear {

public static int buscar(int[]array,int valorProcurado) {

//Itera sobre cada elemento do array, começando no índice 0

for(int i=0;i< array.length;i++) {

//Compara o elemento atual (array[i]) com o valor que estamos procurando

if(array[i] == valorProcurado) {

//Se encontrar o valor, retorna índice(posição) onde ele está.

System.out.println("\nBusca Linear: Valor: "+valorProcurado+" encontrado no índice "+i);

return i;

}

}

//Se o loop terminar e o valor não for encontrado, retorna -1 para indicar que o valor não existe no array

System.out.println("\nBusca Linear. Valor: "+valorProcurado+" não encontrado");

return -1;

}

public static void main(String[] args) {

// TODO Auto-generated method stub

int[] idsClientes = {105,201,350,422,599,608};

int idProcurado = 422;

int idInexistente = 999;



buscar(idsClientes,idProcurado);//Exemplo de busca bem sucedida

buscar(idsClientes,idInexistente);//Exemplo de busca sem sucesso

}



}
}
