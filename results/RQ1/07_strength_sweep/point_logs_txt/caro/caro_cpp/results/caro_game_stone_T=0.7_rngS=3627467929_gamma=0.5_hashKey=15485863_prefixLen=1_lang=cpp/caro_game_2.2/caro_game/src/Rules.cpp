#include "Rules.h"
#include <vector>

// Check if there is a winner on the board
bool Rules::check_win() {
    // For this implementation, we'll use a simple 3x3 board representation
    // where 0 represents empty, 1 represents player X, and 2 represents player O
    static std::vector<std::vector<int>> board = {
        {0, 0, 0},
        {0, 0, 0},
        {0, 0, 0}
    };
    
    // Check rows for a win
    for (int i = 0; i < 3; i++) {
        if (board[i][0] != 0 && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
            return true;
        }
    }
    
    // Check columns for a win
    for (int j = 0; j < 3; j++) {
        if (board[0][j] != 0 && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
            return true;
        }
    }
    
    // Check diagonals for a win
    if (board[0][0] != 0 && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
        return true;
    }
    
    if (board[0][2] != 0 && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
        return true;
    }
    
    // No win found
    return false;
}