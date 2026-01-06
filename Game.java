public class Game{
    public static void main(String[] args){
        TicTacToe t = new TicTacToe();
        Player p1 = new HumanPlayer("Prena", 'X');
        Player p2 = new AIPlayer("AI", 'O');

        Player cp;
        cp = p1;

        while(true){
            System.out.println(cp.name + "'s turn");
            cp.makeMove();
            TicTacToe.dispBoard();

            if(TicTacToe.checkRowWin() || TicTacToe.checkColWin() || TicTacToe.checkDiagWin()){
                System.out.println(cp.name + " has won");
                break;
            }
            else if(TicTacToe.checkDraw()){
                System.out.println("Game is draw");
                break;
            }
            else{
                if(cp == p1){
                    cp = p2;
                }
                else{
                    cp = p1;
                }
            }
            
        }
    }
} 