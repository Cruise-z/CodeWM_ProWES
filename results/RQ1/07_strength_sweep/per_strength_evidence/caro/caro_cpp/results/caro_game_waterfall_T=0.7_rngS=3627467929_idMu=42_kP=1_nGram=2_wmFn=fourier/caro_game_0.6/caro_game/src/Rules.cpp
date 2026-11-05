#include "Rules.h"
#include <stdexcept>

Rules::Rules() : current_player('X') {
    initialize_board();
}

void Rules::initialize_board() {
    board = std::vector<std::vector<char>>(3, std::vector<char>(3, ' '));
}

bool Rules::is_valid_move(int position) const {
    if (position < 0 || position > 8) {
        return false;
    }
    
    int row = position / 3;
    int col = position % 3;
    
    return board[row][col] == ' ';
}

bool Rules::place_mark(int position, char mark) {
    if (!is_valid_move(position)) {
        return false;
    }
    
    int row = position / 3;
    int col = position % 3;
    
    board[row][col] = mark;
    return true;
}

bool Rules::check_win() const {
    // Check rows
    for (int i = 0; i < 3; i++) {
        if (board[i][0] != ' ' && 
            board[i][0] == board[i][1] && 
            board[i][1] == board[i][2]) {
            return true;
        }
    }
    
    // Check columns
    for (int i = 0; i < 3; i++) {
        if (board[0][i] != ' ' && 
            board[0][i] == board[1][i] && 
            board[1][i] == board[2][i]) {
            return true;
        }
    }
    
    // Check diagonals
    if (board[0][0] != ' ' && 
        board[0][0] == board[1][1] && 
        board[1][1] == board[2][2]) {
        return true;
    }
    
    if (board[0][2] != ' ' && 
        board[0][2] == board[1][1] && 
        board[1][1] == board[2][0]) {
        return true;
    }
    
    return false;
}

bool Rules::check_draw() const {
    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            if (board[i][j] == ' ') {
                return false;
            }
        }
    }
    return true;
}

void Rules::switch_player() {
    current_player = (current_player == 'X') ? 'O' : 'X';
}

char Rules::get_current_player() const {
    return current_player;
}

const std::vector<std::vector<char>>& Rules::get_board() const {
    return board;
}