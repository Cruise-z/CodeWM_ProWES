#include "Player.h"
#include <algorithm>

void Player::place_mark(int position) {
    // Check if position is valid (0-8 for a 3x3 board)
    if (position >= 0 && position <= 8) {
        // Check if position is already occupied
        if (std::find(marks_.begin(), marks_.end(), position) == marks_.end()) {
            marks_.push_back(position);
        }
    }
}

const std::vector<int>& Player::get_marks() const {
    return marks_;
}