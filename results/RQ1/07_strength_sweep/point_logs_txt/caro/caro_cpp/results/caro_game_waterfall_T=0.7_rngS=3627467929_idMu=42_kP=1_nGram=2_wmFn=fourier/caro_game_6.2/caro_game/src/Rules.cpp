#include "Rules.h"

// Constructor
Rules::Rules() = default;

// Destructor
Rules::~Rules() = default;

// Check if the specified player has won the game
// Returns true if the player has won, false otherwise
bool Rules::check_win(const std::array<std::array<int, 3>, 3>& board, int player_id) const {
    return check_row(board, player_id) || 
           check_column(board, player_id) || 
           check_diagonal(board, player_id);
}

// Check if the game is a draw (board is full and no winner)
// Returns true if the game is a draw, false otherwise
bool Rules::is_draw(const std::array<std::array<int, 3>, 3>& board) const {
    // Check if the board is full (no empty cells)
    for (const auto& row : board) {
        for (const auto& cell : row) {
            if (cell == 0) {
                return false; // Found an empty cell, game is not a draw
            }
        }
    }
    
    // Board is full, check if there's a winner
    return !check_win(board, 1) && !check_win(board, 2);
}

// Helper function to check if a player has three marks in a row
bool Rules::check_row(const std::array<std::array<int, 3>, 3>& board, int player_id) const {
    for (const auto& row : board) {
        if (row[0] == player_id && row[1] == player_id && row[2] == player_id) {
            return true;
        }
    }
    return false;
}

// Helper function to check if a player has three marks in a column
bool Rules::check_column(const std::array<std::array<int, 3>, 3>& board, int player_id) const {
    for (int col = 0; col < 3; ++col) {
        if (board[0][col] == player_id && 
            board[1][col] == player_id && 
            board[2][col] == player_id) {
            return true;
        }
    }
    return false;
}

// Helper function to check if a player has three marks in a diagonal
bool Rules::check_diagonal(const std::array<std::array<int, 3>, 3>& board, int player_id) const {
    // Check main diagonal (top-left to bottom-right)
    if (board[0][0] == player_id && 
        board[1][1] == player_id && 
        board[2][2] == player_id) {
        return true;
    }
    
    // Check anti-diagonal (top-right to bottom-left)
    if (board[0][2] == player_id && 
        board[1][1] == player_id && 
        board[2][0] == player_id) {
        return true;
    }
    
    return false;
}