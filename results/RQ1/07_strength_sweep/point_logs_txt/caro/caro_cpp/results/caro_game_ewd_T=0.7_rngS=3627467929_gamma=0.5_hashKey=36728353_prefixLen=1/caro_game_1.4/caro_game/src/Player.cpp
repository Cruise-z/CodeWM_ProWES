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
 * @param position The position (0-8) where the mark should be placed
 */
void Player::place_mark(int position) {
    // In a full implementation, this would store the position
    // For now, we just accept the parameter to satisfy the interface
    (void)position;
}