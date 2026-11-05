#include "Player.h"
#include <vector>
#include <array>

// Constructor
Player::Player() = default;

// Destructor
Player::~Player() = default;

// Place a mark on the board at the specified position
// Returns true if the move was valid, false otherwise
bool Player::place_mark(int row, int col, std::array<std::array<int, 3>, 3>& board) {
    // Validate input range
    if (row < 0 || row > 2 || col < 0 || col > 2) {
        return false;
    }
    
    // Validate that the position is empty
    if (board[row][col] != 0) {
        return false;
    }
    
    // Place the mark (using player ID 1 for simplicity in this basic implementation)
    board[row][col] = 1;
    
    return true;
}