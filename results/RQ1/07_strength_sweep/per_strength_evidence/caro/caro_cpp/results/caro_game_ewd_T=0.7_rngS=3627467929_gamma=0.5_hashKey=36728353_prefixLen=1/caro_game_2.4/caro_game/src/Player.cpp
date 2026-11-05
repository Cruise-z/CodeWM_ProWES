#include "Player.h"
#include <vector>

/**
 * @brief Construct a new Player object
 */
Player::Player() {
    // Initialize the player with an empty board state
    board_state_.resize(9, 0); // 0 means empty, 1 means player 1, 2 means player 2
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
    
    // Check if position is already occupied
    if (board_state_[position] != 0) {
        return false;
    }
    
    // Place the mark (assuming player number 1 for this implementation)
    board_state_[position] = 1;
    return true;
}