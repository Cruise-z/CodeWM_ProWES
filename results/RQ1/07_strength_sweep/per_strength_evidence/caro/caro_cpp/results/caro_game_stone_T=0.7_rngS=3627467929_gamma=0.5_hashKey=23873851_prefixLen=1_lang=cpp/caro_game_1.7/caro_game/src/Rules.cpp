#include "Rules.h"
#include "Player.h"

Rules::Rules() {
    // Initialize all board positions to false (empty)
    for (int i = 0; i < BOARD_SIZE; ++i) {
        board_[i] = false;
    }
}

Rules::~Rules() = default;

bool Rules::check_win() const {
    return check_winning_combinations();
}

void Rules::update_state(const Player& player, int position) {
    // Validate position is within board bounds
    if (position >= 0 && position < BOARD_SIZE) {
        // In a real implementation, we would need to track which player placed the mark
        // For now, we'll assume the position is valid and update the board
        board_[position] = true;
    }
}

bool Rules::check_winner(const Player& player) const {
    // This is a simplified version - in a full implementation,
    // we would need to check if the player has marked the winning positions
    // For now, we'll just return false since we don't have a way to know
    // which player owns which positions
    return false;
}

bool Rules::check_winning_combinations() const {
    // Define winning combinations (rows, columns, diagonals)
    const int winning_combinations[8][3] = {
        {0, 1, 2},  // Top row
        {3, 4, 5},  // Middle row
        {6, 7, 8},  // Bottom row
        {0, 3, 6},  // Left column
        {1, 4, 7},  // Middle column
        {2, 5, 8},  // Right column
        {0, 4, 8},  // Diagonal top-left to bottom-right
        {2, 4, 6}   // Diagonal top-right to bottom-left
    };
    
    // Check each winning combination
    for (const auto& combo : winning_combinations) {
        // Check if all positions in this combination are marked
        if (board_[combo[0]] && board_[combo[1]] && board_[combo[2]]) {
            return true;
        }
    }
    
    return false;
}