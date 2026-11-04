#include "Player.h"
#include <algorithm>

void Player::place_mark(int position) {
    // Check if the position is already taken
    if (std::find(marks_.begin(), marks_.end(), position) != marks_.end()) {
        return; // Position already taken, do nothing
    }
    
    // Place the mark at the specified position
    marks_.push_back(position);
}

const std::vector<int>& Player::get_marks() const {
    return marks_;
}