#include "Rules.h"

// Constructor
Rules::Rules() = default;

// Destructor
Rules::~Rules() = default;

// Check if the specified player has won the game
bool Rules::check_win(const std::vector<int>& board, int player_id) const {
    // Check rows
    for (int i = 0; i < 9; i += 3) {
        if (check_line(board, i, i+1, i+2, player_id)) {
            return true;
        }
    }
    
    // Check columns
    for (int i = 0; i < 3; i++) {
        if (check_line(board, i, i+3, i+6, player_id)) {
            return true;
        }
    }
    
    // Check diagonals
    if (check_line(board, 0, 4, 8, player_id)) {
        return true;
    }
    if (check_line(board, 2, 4, 6, player_id)) {
        return true;
    }
    
    return false;
}

// Check if the game is a draw (board is full and no winner)
bool Rules::check_draw(const std::vector<int>& board) const {
    // Check if board is full
    for (int cell : board) {
        if (cell == 0) {
            return false; // Found an empty cell
        }
    }
    
    // Board is full, check if there's a winner
    return !check_win(board, 1) && !check_win(board, 2);
}

// Check if a move is valid (position is within bounds and cell is empty)
bool Rules::is_valid_move(const std::vector<int>& board, int position) const {
    // Position must be within bounds
    if (position < 0 || position >= 9) {
        return false;
    }
    
    // Cell must be empty
    return board[position] == 0;
}

// Helper function to check if a line (row, column, or diagonal) has winning pattern
bool Rules::check_line(const std::vector<int>& board, int pos1, int pos2, int pos3, int player_id) const {
    return (board[pos1] == player_id && 
            board[pos2] == player_id && 
            board[pos3] == player_id);
}