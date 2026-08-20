public class Main {

    public static void main(String[] args) {

        Insumo pao = new Insumo(1, "Pao", 1.50);
        Insumo carne = new Insumo(2, "Carne", 4.50);
        Insumo queijo = new Insumo(3, "Queijo", 2.00);
        Insumo bacon = new Insumo(4, "Bacon", 3.50);
        Insumo salada = new Insumo(5, "Salada", 1.00);
        Insumo picles = new Insumo(6, "Picles", 2.00);

        ItemCardapio pcq = new ItemCardapio(1, "PCQ");
        ItemCardapio xbacon = new ItemCardapio(2, "X-Bacon");
        ItemCardapio xsalada = new ItemCardapio(3, "X-Salada");
        ItemCardapio xburguer = new ItemCardapio(4, "X-Burguer");

        pcq.adicionarIngrediente(pao);
        pcq.adicionarIngrediente(carne);
        pcq.adicionarIngrediente(queijo);

        xbacon.adicionarIngrediente(pao);
        xbacon.adicionarIngrediente(carne);
        xbacon.adicionarIngrediente(queijo);
        xbacon.adicionarIngrediente(bacon);

        xsalada.adicionarIngrediente(pao);
        xsalada.adicionarIngrediente(carne);
        xsalada.adicionarIngrediente(queijo);
        xsalada.adicionarIngrediente(salada);

        xburguer.adicionarIngrediente(pao);
        xburguer.adicionarIngrediente(carne);
        xburguer.adicionarIngrediente(queijo);
        xburguer.adicionarIngrediente(picles);

        Cliente cliente1 = new Cliente(1, "Juvenal");
        Cliente cliente2 = new Cliente(2, "Juvencio");
        Cliente cliente3 = new Cliente(3, "Jurandir");

        Pedido pedido = new Pedido(1, cliente1);
        pedido.adicionarItem(pcq);
        pedido.adicionarItem(xbacon);

        pedido.imprimirRecibo();

    }

}
