//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Conditions conditions=new Conditions();  //1
        conditions.checkScore();


    Logical logical = new Logical();    //2
        logical.enterToCinema();


    ForLoop loop = new ForLoop();     //3
        loop.loop();

    WhileLoop loop2 = new WhileLoop()   ;   //4
    loop2.loop2();


    DoWhile doWhile = new DoWhile();    //5
    doWhile.doWhile();


    Combined combined = new Combined();  //6
    combined.combined();
}
