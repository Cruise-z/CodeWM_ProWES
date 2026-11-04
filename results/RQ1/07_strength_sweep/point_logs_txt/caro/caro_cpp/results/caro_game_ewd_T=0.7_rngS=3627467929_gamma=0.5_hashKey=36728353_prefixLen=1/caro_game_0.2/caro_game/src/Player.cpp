#include "Player.h"

Player::Player() : player_id_('X') {}

Player::~Player() = default;

bool Player::place_mark(int position) {
    // In a real implementation, this would place a mark on the board
    // For now, we'll just return true to indicate success
    // The actual board state management is handled by the Rules class
    return true;
}