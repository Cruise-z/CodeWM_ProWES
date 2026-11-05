#include "Player.h"
#include <vector>

// Constructor
Player::Player() = default;

// Destructor
Player::~Player() = default;

// Place a mark on the board at the specified position
// Returns true if the move was valid, false otherwise
bool Player::place_mark(std::vector<int>& board, int position, int player_id) {
    // Check if the position is valid
    if (position < 0 || position >= static_cast<int>(board.size())) {
        return false;
    }
    
    // Check if the position is already occupied
    if (board[position] != 0) {
        return false;
    }
    
    // Place the mark
    board[position] = player_id;
    
    return true;
}