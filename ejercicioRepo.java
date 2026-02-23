double radio;
final double PI = 3.141592;
double area;
Scanner scan = new Scanner(System.in);

System.out.println("Indica el radio: ");
radio = scan.nextDouble();

area = PI * radio * radio;

System.out.println("El area del circulo es: " + area); 
