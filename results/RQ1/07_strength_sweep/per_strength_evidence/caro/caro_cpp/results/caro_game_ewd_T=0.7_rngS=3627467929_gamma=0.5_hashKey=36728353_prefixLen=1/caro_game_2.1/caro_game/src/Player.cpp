#include "Player.h"
#include <vector>

/**
 * @brief Construct a new Player object
 */
Player::Player() {
    // Initialize the player with an empty board state
    board_state_.resize(9, 0); // 0 represents empty cell
}

/**
 * @brief Destroy the Player object
 */
Player::~Player() = default;

/**
 * @brief Place a mark at the specified position
 * 
 * @param position The position (0-8) where the mark should be placed
 * @return true if the mark was successfully placed
 * @return false if the position is invalid or already occupied
 */
bool Player::place_mark(int position) {
    // Check if position is valid (0-8)
    if (position < 0 || position > 8) {
        return false;
    }
    
    // Check if the position is already occupied
    if (board_state_[position] != 0) {
        return false;
    }
    
    // Place the mark (using 1 to represent player 1's mark)
    board_state_[position] = 1;
    return true;
}