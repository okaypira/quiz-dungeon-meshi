import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=================================================================");
        System.out.println("Faculdade: Faculdade Alfredo Nasser (UNIFAN)");
        System.out.println("Aluno: Rhuan Pabllo Oliveira");
        System.out.println("Professor: Brenno Pimenta");
        System.out.println("=================================================================");
        System.out.println("         QUIZ TEMÁTICO: DUNGEON MESHI (DELICIOUS IN DUNGEON)     ");
        System.out.println("=================================================================\n");

        List<Questao> questoes = carregarQuestoes();
        int acertos = 0;

        for (int i = 0; i < questoes.size(); i++) {
            System.out.println("--- Questão " + (i + 1) + " de " + questoes.size() + " ---");
            Questao q = questoes.get(i);
            q.escrevaQuestao();
            String respostaUsuario = q.leiaResposta(scanner);

            if (q.isCorreta(respostaUsuario)) {
                acertos++;
            }
        }

        double porcentagem = ((double) acertos / questoes.size()) * 100.0;

        System.out.println("=================================================================");
        System.out.println("RESULTADO FINAL DO QUIZ");
        System.out.println("Total de questões: " + questoes.size());
        System.out.println("Quantidade de acertos: " + acertos);
        System.out.printf("Porcentagem de acertos: %.2f%%\n", porcentagem);
        System.out.println("=================================================================");
        System.out.println("Obrigado por participar do Quiz! Boa jornada na masmorra.");

        scanner.close();
    }

    private static List<Questao> carregarQuestoes() {
        List<Questao> lista = new ArrayList<>();

        lista.add(new Questao(
                "1. Qual é o principal objetivo do grupo de Laios ao retornar às pressas para a masmorra no início da história?",
                "A) Encontrar o tesouro real do Mago Louco",
                "B) Resgatar Falin antes que ela seja completamente digerida pelo Dragão Vermelho",
                "C) Derrotar o rei demônio da ilha",
                "D) Coletar ingredientes raros para abrir um restaurante",
                "E) Recuperar a espada mágica perdida de Chilchuck",
                "B"
        ));

        lista.add(new Questao(
                "2. Qual é a principal motivação de Laios para cozinhar e comer monstros dentro da masmorra?",
                "A) Ganância e desejo de economizar moedas de ouro",
                "B) Uma maldição lançada por um espírito",
                "C) Sobrevivência sem suprimentos aliada a uma obsessão genuína por monstros",
                "D) Ordens diretas do governador da ilha",
                "E) Apostas feitas com antigos membros de sua guilda",
                "C"
        ));

        lista.add(new Questao(
                "3. Qual é a raça e a especialidade principal de Chilchuck dentro da equipe?",
                "A) Gnomo - Magia elemental",
                "B) Elfo - Alquimia e poções",
                "C) Anão - Forja e combate pesado",
                "D) Meio-pé (Half-foot) - Desarmamento de armadilhas e abertura de fechaduras",
                "E) Homem-fera - Rastreamento noturno",
                "D"
        ));

        lista.add(new Questao(
                "4. Qual foi o primeiro prato preparado por Senshi para o grupo de Laios no primeiro andar?",
                "A) Ensopado de Escorpião Gigante e Cogumelo Ambulante",
                "B) Omelete de Mandrágora e Morcego Gigante",
                "C) Assado de Basilisco com ervas",
                "D) Sopa de Mimic com algas",
                "E) Torta de Armadura Viva",
                "A"
        ));

        lista.add(new Questao(
                "5. Qual é a verdadeira natureza biológica das 'Armaduras Vivas' revelada por Laios?",
                "A) Espíritos presos em placas de ferro",
                "B) Autômatos movidos a cristais de mana",
                "C) Colônias de moluscos semelhantes a mexilhões que controlam as peças de metal",
                "D) Esqueletos reanimados por necromancia",
                "E) Mimics disfarçados de equipamentos",
                "C"
        ));

        lista.add(new Questao(
                "6. Como os aventureiros normalmente conseguem ressuscitar companheiros que morrem dentro da masmorra?",
                "A) Usando poções vendidas na superfície",
                "B) O feitiço da masmorra impede que a alma deixe o corpo completamente, permitindo magia de cura se o corpo estiver intacto",
                "C) Fazendo um pacto direto com o Dragão Vermelho",
                "D) Levando os restos mortais até o templo élfico fora da ilha",
                "E) Apenas através de sacrifícios equivalentes",
                "B"
        ));

        lista.add(new Questao(
                "7. Qual é a forma correta de colher uma Mandrágora sem sofrer os efeitos mortais de seu grito?",
                "A) Queimando suas folhas antes de puxar a raiz",
                "B) Cortando sua cabeça antes de arrancá-la do solo ou usando um cão treinado",
                "C) Jogando água benta sobre a terra",
                "D) Colhendo-a apenas durante a lua cheia",
                "E) Congelando a planta com magia de gelo",
                "B"
        ));

        lista.add(new Questao(
                "8. Qual o nome da espada mágica utilizada por Laios que vibra e emite sons quando há monstros por perto?",
                "A) Excalibur",
                "B) Kensuke",
                "C) Durandil",
                "D) Gram",
                "E) Masamune",
                "B"
        ));

        lista.add(new Questao(
                "9. Qual tipo de magia proibida Marcille utiliza como último recurso para ressuscitar Falin?",
                "A) Magia de Invocação Celestial",
                "B) Magia Antiga (Magia Negra)",
                "C) Alquimia Dracônica",
                "D) Necromancia Élfrica Pura",
                "E) Feitiçaria Espiritual dos Anões",
                "B"
        ));

        lista.add(new Questao(
                "10. Quem é o governante original e criador da masmorra antes de ela ser tomada pelo Mago Louco?",
                "A) Delgal, o Rei Dourado",
                "B) Thistle",
                "C) Kabru",
                "D) Shuro (Toshiro Nakamoto)",
                "E) Mithrun",
                "A"
        ));

        lista.add(new Questao(
                "11. Qual personagem mulher-fera ninja se junta ao grupo de Laios após abandonar a comitiva de Shuro?",
                "A) Rinsha",
                "B) Maizuru",
                "C) Izutsumi",
                "D) Tade",
                "E) Namari",
                "C"
        ));

        lista.add(new Questao(
                "12. O que o Mago Louco Thistle fez com o Dragão Vermelho após Falin ser ressuscitada usando a carne da fera?",
                "A) Transformou-o em uma estátua de pedra",
                "B) Fundiu o corpo e a alma de Falin com o Dragão Vermelho, criando uma quimera",
                "C) Selou o dragão no primeiro andar",
                "D) Destruiu completamente a masmorra",
                "E) Transferiu a alma do dragão para Laios",
                "B"
        ));

        lista.add(new Questao(
                "13. Qual ferramenta cotidiana Senshi carrega consigo como seu equipamento mais precioso para cozinhar?",
                "A) Uma faca forjada com escama de dragão",
                "B) Uma panela wok feita de mithril (originalmente um escudo de anão)",
                "C) Um caldeirão encantado que ferve sem fogo",
                "D) Uma colher de prata purificadora",
                "E) Um fogareiro portátil élfico",
                "B"
        ));

        lista.add(new Questao(
                "14. Qual é a relação de parentesco entre Laios e Falin?",
                "A) Primos de primeiro grau",
                "B) Irmãos (Laios é o irmão mais velho de Falin)",
                "C) Amigos de infância sem laços sanguíneos",
                "D) Marido e mulher",
                "E) Meio-irmãos por parte de pai",
                "B"
        ));

        lista.add(new Questao(
                "15. Quem é a autora do mangá original 'Dungeon Meshi'?",
                "A) Hiromu Arakawa",
                "B) Ryoko Kui",
                "C) Kamome Shirahama",
                "D) Koyoharu Gotouge",
                "E) Paru Itagaki",
                "B"
        ));

        return lista;
    }
}