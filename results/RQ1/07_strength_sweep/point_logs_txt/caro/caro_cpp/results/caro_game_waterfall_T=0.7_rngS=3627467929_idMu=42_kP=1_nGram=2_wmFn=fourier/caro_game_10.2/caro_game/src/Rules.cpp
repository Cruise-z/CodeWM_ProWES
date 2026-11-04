#include "Rules.h"
#include <vector>

// Constructor
Rules::Rules() = default;

// Destructor
Rules::~Rules() = default;

// Check if the specified player has won the game
// Returns true if the player has won, false otherwise
bool Rules::check_win(const std::vector<int>& board, int player_id) const {
    // Define winning combinations for a 3x3 board
    // Rows
    if ((board[0] == player_id && board[1] == player_id && board[2] == player_id) ||
        (board[3] == player_id && board[4] == player_id && board[5] == player_id) ||
        (board[6] == player_id && board[7] == player_id && board[8] == player_id) ||
        // Columns
        (board[0] == player_id && board[3] == player_id && board[6] == player_id) ||
        (board[1] == player_id && board[4] == player_id && board[7] == player_id) ||
        (board[2] == player_id && board[5] == player_id && board[8] == player_id) ||
        // Diagonals
        (board[0] == player_id && board[4] == player_id && board[8] == player_id) ||
        (board[2] == player_id && board[4] == player_id && board[6] == player_id)) {
        return true;
    }
    
    return false;
}

// Check if the game is a draw (board is full and no winner)
// Returns true if the game is a draw, false otherwise
bool Rules::is_draw(const std::vector<int>& board) const {
    // Check if the board is full (no zeros left)
    bool is_full = true;
    for (int cell : board) {
        if (cell == 0) {
            is_full = false;
            break;
        }
    }
    
    // If board is full and no winner, it's a draw
    if (is_full && !check_win(board, 1) && !check_win(board, 2)) {
        return true;
    }
    
    return false;
}

// Check if a position on the board is valid (within bounds and empty)
// Returns true if the position is valid, false otherwise
bool Rules::is_valid_position(const std::vector<int>& board, int position) const {
    // Check if position is within valid range
    if (position < 0 || position >= static_cast<int>(board.size())) {
        return false;
    }
    
    // Check if position is empty
    if (board[position] != 0) {
        return false;
    }
    
    return true;
}