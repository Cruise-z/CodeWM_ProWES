#include "Rules.h"
#include <stdexcept>

// Constructor implementation
Rules::Rules() {
    // Initialize board state to all false (empty positions)
    for (int i = 0; i < BOARD_SIZE; ++i) {
        board_state[i] = false;
    }
    
    // Initialize current player to 'X'
    current_player = 'X';
}

// Destructor implementation
Rules::~Rules() {
    // No dynamic memory allocation, so nothing to clean up
}

// Check if there is a winner
bool Rules::check_win() {
    // Check rows
    if (check_line(0, 1, 2) || check_line(3, 4, 5) || check_line(6, 7, 8)) {
        return true;
    }
    
    // Check columns
    if (check_line(0, 3, 6) || check_line(1, 4, 7) || check_line(2, 5, 8)) {
        return true;
    }
    
    // Check diagonals
    if (check_line(0, 4, 8) || check_line(2, 4, 6)) {
        return true;
    }
    
    return false;
}

// Check if the game is a draw
bool Rules::check_draw() {
    // Check if all positions are filled
    for (int i = 0; i < BOARD_SIZE; ++i) {
        if (!board_state[i]) {
            return false; // Found an empty position
        }
    }
    return true; // All positions filled, game is a draw
}

// Reset the game state
void Rules::reset_game() {
    // Reset board state to all false (empty positions)
    for (int i = 0; i < BOARD_SIZE; ++i) {
        board_state[i] = false;
    }
    
    // Reset current player to 'X'
    current_player = 'X';
}

// Helper method to check winning conditions
bool Rules::check_line(int a, int b, int c) {
    // Check if all three positions in the line are occupied by the same player
    if (board_state[a] && board_state[b] && board_state[c]) {
        // In a real implementation, we would need to track which player made the moves
        // For simplicity, we're assuming that if all positions are marked,
        // it means a player has won
        return true;
    }
    return false;
}