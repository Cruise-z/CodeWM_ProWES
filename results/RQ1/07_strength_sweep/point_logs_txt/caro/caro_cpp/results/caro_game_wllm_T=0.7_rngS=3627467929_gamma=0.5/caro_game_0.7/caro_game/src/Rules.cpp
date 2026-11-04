#include "Rules.h"
#include <stdexcept>

Rules::Rules() {
    // Initialize the 3x3 board with all zeros (empty cells)
    board_.resize(3, std::vector<int>(3, 0));
}

bool Rules::check_win() const {
    // Check rows
    for (int i = 0; i < 3; ++i) {
        if (board_[i][0] != 0 && board_[i][0] == board_[i][1] && board_[i][1] == board_[i][2]) {
            return true;
        }
    }

    // Check columns
    for (int j = 0; j < 3; ++j) {
        if (board_[0][j] != 0 && board_[0][j] == board_[1][j] && board_[1][j] == board_[2][j]) {
            return true;
        }
    }

    // Check diagonals
    if (board_[0][0] != 0 && board_[0][0] == board_[1][1] && board_[1][1] == board_[2][2]) {
        return true;
    }
    
    if (board_[0][2] != 0 && board_[0][2] == board_[1][1] && board_[1][1] == board_[2][0]) {
        return true;
    }

    return false;
}

bool Rules::check_draw() const {
    // Check if all cells are filled and there's no winner
    for (int i = 0; i < 3; ++i) {
        for (int j = 0; j < 3; ++j) {
            if (board_[i][j] == 0) {
                return false; // Found an empty cell
            }
        }
    }
    return !check_win(); // Draw if board is full and no one has won
}

bool Rules::make_move(int position, int player_id) {
    // Validate player ID
    if (player_id != 1 && player_id != 2) {
        return false;
    }
    
    // Convert 1D position to 2D coordinates
    int row = position / 3;
    int col = position % 3;
    
    // Validate position range
    if (row < 0 || row > 2 || col < 0 || col > 2) {
        return false;
    }
    
    // Check if the cell is already occupied
    if (board_[row][col] != 0) {
        return false;
    }
    
    // Make the move
    board_[row][col] = player_id;
    return true;
}

const std::vector<std::vector<int>>& Rules::get_board() const {
    return board_;
}

void Rules::reset_board() {
    // Reset the board to initial state (all zeros)
    for (int i = 0; i < 3; ++i) {
        for (int j = 0; j < 3; ++j) {
            board_[i][j] = 0;
        }
    }
}