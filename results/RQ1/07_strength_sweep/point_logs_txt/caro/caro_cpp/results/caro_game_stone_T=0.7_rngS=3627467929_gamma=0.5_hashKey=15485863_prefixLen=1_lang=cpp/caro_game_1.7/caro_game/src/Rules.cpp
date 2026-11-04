#include "Rules.h"
#include <algorithm>

Rules::Rules() {
    // Initialize all board positions to false (empty)
    std::fill(board_state, board_state + BOARD_SIZE, false);
    current_player = 'X';
}

Rules::~Rules() {
    // Destructor implementation
}

bool Rules::check_win() {
    // Check all possible winning lines
    // Rows
    if (check_line(0, 1, 2, current_player)) return true;
    if (check_line(3, 4, 5, current_player)) return true;
    if (check_line(6, 7, 8, current_player)) return true;
    
    // Columns
    if (check_line(0, 3, 6, current_player)) return true;
    if (check_line(1, 4, 7, current_player)) return true;
    if (check_line(2, 5, 8, current_player)) return true;
    
    // Diagonals
    if (check_line(0, 4, 8, current_player)) return true;
    if (check_line(2, 4, 6, current_player)) return true;
    
    return false;
}

bool Rules::check_draw() {
    // Check if all positions are filled and no winner
    for (int i = 0; i < BOARD_SIZE; ++i) {
        if (!board_state[i]) {
            return false; // Found an empty position
        }
    }
    return !check_win(); // If board is full and no win, it's a draw
}

void Rules::reset_game() {
    // Reset all board positions to false (empty)
    std::fill(board_state, board_state + BOARD_SIZE, false);
    current_player = 'X';
}

bool Rules::check_winner_for_player(char player) {
    // Check all possible winning lines for a specific player
    // Rows
    if (check_line(0, 1, 2, player)) return true;
    if (check_line(3, 4, 5, player)) return true;
    if (check_line(6, 7, 8, player)) return true;
    
    // Columns
    if (check_line(0, 3, 6, player)) return true;
    if (check_line(1, 4, 7, player)) return true;
    if (check_line(2, 5, 8, player)) return true;
    
    // Diagonals
    if (check_line(0, 4, 8, player)) return true;
    if (check_line(2, 4, 6, player)) return true;
    
    return false;
}

bool Rules::check_line(int a, int b, int c, char player) {
    // Check if three positions form a line for the given player
    return (board_state[a] && board_state[b] && board_state[c]);
}