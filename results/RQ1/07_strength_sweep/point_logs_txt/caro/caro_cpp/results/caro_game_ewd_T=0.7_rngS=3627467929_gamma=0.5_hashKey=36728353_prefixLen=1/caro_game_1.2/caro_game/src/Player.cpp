#include "Player.h"

/**
 * @brief Construct a new Player object
 */
Player::Player() = default;

/**
 * @brief Destroy the Player object
 */
Player::~Player() = default;

/**
 * @brief Place a mark at the specified position
 * 
 * This method allows a player to place their mark on the game board
 * at the given position. The position is expected to be within valid
 * range (typically 0-8 for a 3x3 board).
 * 
 * @param position The position where the mark should be placed
 */
void Player::place_mark(int position) {
    // In a real implementation, this would store the position
    // For now, we just accept the parameter to satisfy the interface
    (void)position;
}