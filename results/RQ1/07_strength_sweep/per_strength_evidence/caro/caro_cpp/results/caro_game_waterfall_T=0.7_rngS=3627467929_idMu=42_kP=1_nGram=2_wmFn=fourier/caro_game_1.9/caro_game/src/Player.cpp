#include "Player.h"

void Player::place_mark(int position) {
    marks.push_back(position);
}

const std::vector<int>& Player::get_marks() const {
    return marks;
}