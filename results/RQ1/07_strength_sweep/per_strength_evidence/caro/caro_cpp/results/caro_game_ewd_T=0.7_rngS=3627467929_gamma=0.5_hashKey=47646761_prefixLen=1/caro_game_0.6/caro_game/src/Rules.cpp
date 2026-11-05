#include "Rules.h"
#include <algorithm>
#include <stdexcept>

Rules::Rules() {
    initialize_board();
}

void Rules::initialize_board() {
    board.assign(3, std::vector<char>(3, ' '));
}

bool Rules::check_win() const {
    // Check rows
    for (int i = 0; i < 3; ++i) {
        if (board[i][0] != ' ' && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
            return true;
        }
    }
    
    // Check columns
    for (int j = 0; j < 3; ++j) {
        if (board[0][j] != ' ' && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
            return true;
        }
    }
    
    // Check diagonals
    if (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
        return true;
    }
    
    if (board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
        return true;
    }
    
    return false;
}

bool Rules::check_draw() const {
    // Check if all cells are filled and there's no winner
    for (int i = 0; i < 3; ++i) {
        for (int j = 0; j < 3; ++j) {
            if (board[i][j] == ' ') {
                return false;
            }
        }
    }
    
    // If board is full and no winner, it's a draw
    return !check_win();
}

bool Rules::make_move(int position, char player) {
    if (player != 'X' && player != 'O') {
        return false;
    }
    
    if (position < 0 || position > 8) {
        return false;
    }
    
    // Convert position to row and column (0-8 maps to 0-2 for both)
    int row = position / 3;
    int col = position % 3;
    
    // Check if position is already occupied
    if (board[row][col] != ' ') {
        return false;
    }
    
    // Make the move
    board[row][col] = player;
    return true;
}

const std::vector<std::vector<char>>& Rules::get_board() const {
    return board;
}

void Rules::reset_board() {
    initialize_board();
}