void main() {
    Scanner sc = new Scanner(System.in);
    String aluno;
    double math;
    double history;
    double science;
    double portugues;

    System.out.println("Digite o nome do Aluno: ");
    aluno=sc.next();

    System.out.println("Digite a Nota de Math: ");
    math=sc.nextDouble();

    System.out.println("Digite a nota de History: ");
    history=sc.nextDouble();

    System.out.println("Digite a nota de Science: ");
    science=sc.nextDouble();

    System.out.println("Digite a nota de Português: ");
    portugues= sc.nextDouble();

    double soma = (math+history+science+portugues)/4;

    if (soma < 7) {

        System.out.println("Você Foi reprovado " + aluno+"\n sua média é "+ soma);
    } else{
        System.out.println(" Parabéns\nVocê foi Aprovado "+aluno+"\nSua média foi "+soma);
    }
    }