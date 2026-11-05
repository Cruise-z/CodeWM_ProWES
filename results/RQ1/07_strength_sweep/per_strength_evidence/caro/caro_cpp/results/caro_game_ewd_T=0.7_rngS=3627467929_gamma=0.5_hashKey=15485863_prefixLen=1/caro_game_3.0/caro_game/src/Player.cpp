#include "Player.h"

Player::Player() : player_id_(1) {}

Player::~Player() = default;

bool Player::place_mark(int position) {
    // In a more complete implementation, this would place a mark
    // on the board at the specified position
    // For now, we'll just return true to indicate success
    // In a real game, we'd validate the position and update the board
    return true;
}