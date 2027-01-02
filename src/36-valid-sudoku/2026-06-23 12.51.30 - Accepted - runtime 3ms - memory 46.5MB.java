import java.util.*;

class Solution {
    public boolean isValidSudoku(char[][] board) {

    //     for(int i=0 ; i<9 ; i++){
    //         for(int j=0 ; j<9 ; j++){
    //             if(board[i][j] == '.') continue;
    //             else if( !isValid(i , j ,board)){
    //                 return false;
    //             }
    //         }
    //     }

    //     return true;       
    // }

    // boolean isValid(int row , int col , char[][] board){
    //     char ch = board[row][col];

    //     for(int i=0 ; i<9 ; i++){
    //         if(i != row && board[i][col] == ch){
    //             return false;
    //         }
    //     }

    //     for(int j=0 ; j<9 ;j++){
    //         if(j != col && board[row][j] == ch){
    //             return false;
    //         }
    //     }

    //     int rowStart = row/3*3;
    //     int colStart = col/3*3;

    //     for(int i =rowStart ; i<rowStart+3 ;i++){
    //         for(int j= colStart ; j<colStart+3 ; j++){
    //             if((i != row && j != col) && board[i][j] == ch){
    //                 return false;
    //             }
    //         }
    //     }
    //     return true;


    HashSet<Character>[] row = new HashSet[9];
    HashSet<Character>[] col = new HashSet[9];
    HashSet<Character>[] boxes = new HashSet[9];

    for(int i=0 ; i<9 ; i++){
        row[i] = new HashSet<>();
        col[i] = new HashSet<>();
        boxes[i] = new HashSet<>();
    }

    for(int i=0 ; i<9 ; i++){
        for(int j=0 ; j<9 ;j++){
            if(board[i][j] == '.') continue;
            char ch = board[i][j];

           // int r = i/3*3;
            //int c = j/3*3;
            int b = i/3*3 + j/3;

            // if(r == 0){
            //     if( c == 0) b =0;
            //     else if(c == 3)b = 3;
            //     else if(c == 6) b=6;
            // }else if( r == 3){
            //     if( c == 0) b =1;
            //     else if(c == 3)b = 4;
            //     else if(c == 6) b=7;
            // }else if(r == 6){
            //     if( c == 0) b =2;
            //     else if(c == 3)b = 5;
            //     else if(c == 6) b=8;
            // }

            if(row[i].contains(ch) || col[j].contains(ch) || boxes[b].contains(ch)){
                return false;
            }

            row[i].add(ch);
            col[j].add(ch);
            boxes[b].add(ch);
        }
    }

    return true;
  }
}