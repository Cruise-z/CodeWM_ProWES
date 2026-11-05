#include "Rules.h"
#include <vector>

// Initialize the board state to all zeros (empty cells)
Rules::Rules() : board_state(9, 0) {}

bool Rules::check_win() const {
    // Check rows
    for (int i = 0; i < 9; i += 3) {
        if (board_state[i] != 0 && 
            board_state[i] == board_state[i+1] && 
            board_state[i] == board_state[i+2]) {
            return true;
        }
    }
    
    // Check columns
    for (int i = 0; i < 3; ++i) {
        if (board_state[i] != 0 && 
            board_state[i] == board_state[i+3] && 
            board_state[i] == board_state[i+6]) {
            return true;
        }
    }
    
    // Check diagonals
    if (board_state[0] != 0 && 
        board_state[0] == board_state[4] && 
        board_state[0] == board_state[8]) {
        return true;
    }
    
    if (board_state[2] != 0 && 
        board_state[2] == board_state[4] && 
        board_state[2] == board_state[6]) {
        return true;
    }
    
    return false;
}

bool Rules::is_draw() const {
    // Check if board is full (no empty cells)
    for (int cell : board_state) {
        if (cell == 0) {
            return false; // Found an empty cell
        }
    }
    
    // Board is full, check if there's a winner
    return !check_win();
}

bool Rules::is_valid_position(int position) const {
    return position >= 0 && position <= 8;
}

bool Rules::place_mark(int position, const Player& player) {
    // Validate position
    if (!is_valid_position(position)) {
        return false;
    }
    
    // Check if cell is already occupied
    if (board_state[position] != 0) {
        return false;
    }
    
    // Place the mark (1 for player1, 2 for player2)
    // In a real implementation, we'd determine which player this is
    // For simplicity, we'll assume this is player1's turn
    board_state[position] = 1; // Simplified: always place player1 mark
    
    return true;
}

int Rules::get_board_state() const {
    // Return a simple representation of the board state
    // In a real implementation, this would return the actual board state
    // For now, we'll return a simplified version
    int result = 0;
    for (int i = 0; i < 9; ++i) {
        result |= (board_state[i] << (2 * i)); // Pack 2 bits per cell
    }
    return result;
}