#include "Player.h"

Player::Player() = default;

Player::~Player() = default;

bool Player::place_mark(int position) {
    // In a real implementation, this would validate the position
    // and place a mark on the board
    // For now, we'll assume all positions are valid
    return position >= 0 && position <= 8;
}