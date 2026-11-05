#include "Player.h"

Player::Player() : player_id_(1) {}

Player::~Player() = default;

bool Player::place_mark(int position) {
    // In a more complete implementation, this would place a mark on the board
    // For now, we simply return true to indicate the action was attempted
    // A real implementation would validate the position and update game state
    return true;
}