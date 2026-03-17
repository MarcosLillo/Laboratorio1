public class Main {
    public static void main(String[] args) {
        Cafe cafe1 = new Cafe("capuchino","Grande",2000);
        Cafe cafe2 = new Cafe("mocachino","mediano",1500);
        Cafe cafe3 = new Cafe("Vainilla late","pequeño",1000);

        cafe1.MostrarTicket();
        cafe2.MostrarTicket();
        cafe3.MostrarTicket();


    }
}