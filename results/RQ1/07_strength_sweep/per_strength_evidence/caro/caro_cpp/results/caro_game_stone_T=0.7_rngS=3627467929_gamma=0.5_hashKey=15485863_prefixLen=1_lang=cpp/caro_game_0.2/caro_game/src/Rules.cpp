#include "Rules.h"
#include <algorithm>
#include <stdexcept>

Rules::Rules() {
    // Initialize board with all zeros (empty cells)
    board.fill(0);
}

bool Rules::check_win() const {
    // Check rows
    for (int i = 0; i < 9; i += 3) {
        if (board[i] != 0 && board[i] == board[i+1] && board[i] == board[i+2]) {
            return true;
        }
    }

    // Check columns
    for (int i = 0; i < 3; ++i) {
        if (board[i] != 0 && board[i] == board[i+3] && board[i] == board[i+6]) {
            return true;
        }
    }

    // Check diagonals
    if (board[0] != 0 && board[0] == board[4] && board[0] == board[8]) {
        return true;
    }
    if (board[2] != 0 && board[2] == board[4] && board[2] == board[6]) {
        return true;
    }

    return false;
}

bool Rules::check_draw() const {
    // Check if all cells are filled and there's no winner
    return std::none_of(board.begin(), board.end(), [](int cell) { return cell == 0; }) 
           && !check_win();
}

const std::array<int, 9>& Rules::get_board() const {
    return board;
}

void Rules::place_mark(int position, int player) {
    if (position < 0 || position >= 9) {
        throw std::out_of_range("Position must be between 0 and 8");
    }
    
    if (player != 1 && player != 2) {
        throw std::invalid_argument("Player must be either 1 or 2");
    }
    
    if (board[position] != 0) {
        throw std::invalid_argument("Position already occupied");
    }
    
    board[position] = player;
}

void Rules::reset_board() {
    board.fill(0);
}