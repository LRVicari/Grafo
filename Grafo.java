import java.util.LinkedList;

public class Grafo {
    private int numVertices;
    private LinkedList<Integer> listaAdjacencia[];


    public Grafo(int numVertices) {
        this.numVertices = numVertices;
        listaAdjacencia = new LinkedList[numVertices];


        for (int i = 0; i < numVertices; i++) {
            listaAdjacencia[i] = new LinkedList<>();
        }
    }


    public void adicionarAresta(int origem, int destino) {
        listaAdjacencia[origem].add(destino);
    }


    public void dfs(int verticeInicial) {

        boolean visitados[] = new boolean[numVertices];


        dfsRecursivo(verticeInicial, visitados);
    }


    private void dfsRecursivo(int vertice, boolean visitados[]) {

        visitados[vertice] = true;
        System.out.print(vertice + " ");


        for (int vizinho : listaAdjacencia[vertice]) {

            if (!visitados[vizinho]) {
                dfsRecursivo(vizinho, visitados);
            }
        }
    }

    public static void main(String args[]) {
        Grafo g = new Grafo(4);

        g.adicionarAresta(0, 1);
        g.adicionarAresta(0, 2);
        g.adicionarAresta(1, 2);
        g.adicionarAresta(2, 0);
        g.adicionarAresta(2, 3);
        g.adicionarAresta(3, 3);

        System.out.println("Busca em Profundidade começando do vértice 2:");
        g.dfs(2);
    }
}