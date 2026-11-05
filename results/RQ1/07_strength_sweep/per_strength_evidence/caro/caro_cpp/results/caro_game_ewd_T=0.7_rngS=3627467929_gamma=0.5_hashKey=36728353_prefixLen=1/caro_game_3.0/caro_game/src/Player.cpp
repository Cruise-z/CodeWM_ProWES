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
 * This function allows a player to place their mark (typically X or O)
 * at a given position on the game board.
 * 
 * @param position The position (0-8) where the mark should be placed
 */
void Player::place_mark(int position) {
    // In a real implementation, this would interact with the game board
    // For now, we just accept the position parameter
    (void)position; // Avoid unused parameter warning
}