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
    
    // Place mark (1 for player1, 2 for player2)
    // In a real implementation, we would determine which player this is
    // For simplicity, we'll assume player1 places marks
    board_state[position] = 1;
    
    return true;
}

int Rules::get_board_state() const {
    // This is a simplified version returning a single integer
    // In practice, you might want to return the actual board state
    // or provide a way to access individual cells
    return 0; // Placeholder - in a real implementation, this would return meaningful data
}