package app;

import java.util.Scanner;

import chess.ChessMatch;
import chess.ChessPiece;
import chess.ChessPostion;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ChessMatch chessMatch = new ChessMatch();

        while (true) {
            UI.printBoard(chessMatch.getPieces());
            System.out.println();
            System.out.print("Source: ");
            ChessPostion source = UI.readChessPostion(sc);

            System.out.println();
            System.out.print("Target: ");
            ChessPostion target = UI.readChessPostion(sc);

            ChessPiece capturedPiece = chessMatch.performChessMove(source, target);
        }
    }
}
