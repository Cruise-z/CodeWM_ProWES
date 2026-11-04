#include "Player.h"

Player::Player() = default;

Player::~Player() = default;

bool Player::place_mark(int position) {
    // In a real implementation, this would place a mark on the board
    // For now, we just return true to indicate the action was accepted
    // In a complete implementation, we'd validate the position and update the board state
    return true;
}