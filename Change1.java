void main() {
    IO.print("Enter pay");
    int pay = Integer.parseInt(IO.readln());

    int change;
    int b500 , b100 , b50 , b20 , c10 , c5 , c2 ;

    change = 1000 - pay;

    b500 = change / 500;
    change = change % 500;

    b100 = change / 100;
    change = change % 100;

    b50 = change / 50;
    change = change % 50;

    b20 = change / 20;
    change = change % 20;

    c10 = change / 10;
    change = change % 10;

    c5 = change / 5;
    change = change % 5;

    c2 = change / 2;
    change = change % 2;

    IO.println("Five-hundred note =" + b500 + "note(s)");
    IO.println("Hundred note =" + b100 + "note(s)");
    IO.println("Fifty note =" + b50 + "note(s)");
    IO.println("Twenty note =" + b20 + "note(s)");
    IO.println("Ten coin =" + c10 + "coin(s)");
    IO.println("Five coin =" + c5 + "coin(s)");
    IO.println("Two coin =" + c2 + "coin(s)");
}