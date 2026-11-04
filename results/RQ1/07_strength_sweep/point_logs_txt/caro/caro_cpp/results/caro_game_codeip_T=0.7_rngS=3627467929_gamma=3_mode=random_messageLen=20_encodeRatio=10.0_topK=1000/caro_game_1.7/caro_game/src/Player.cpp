#include "Player.h"

bool Player::place_mark(int position) {
    // In a real implementation, this would place a mark on the board
    // For now, we'll just validate the position
    if (position < 0 || position > 8) {
        return false;
    }
    // In a more complete implementation, we would actually place the mark
    // and return true if successful
    return true;
}

int Player::get_mark() const {
    return mark_;
}

void Player::set_mark(int mark) {
    // Validate the mark (1 for X, 2 for O)
    if (mark == 1 || mark == 2) {
        mark_ = mark;
    }
}