#include "Player.h"
#include <vector>

// Constructor
Player::Player() = default;

// Destructor
Player::~Player() = default;

// Place a mark on the board at the specified position
void Player::place_mark(std::vector<int>& board, int position, int player_id) {
    // Validate position
    if (position >= 0 && position < 9) {
        // Place the mark if the position is empty
        if (board[position] == 0) {
            board[position] = player_id;
        }
    }
}