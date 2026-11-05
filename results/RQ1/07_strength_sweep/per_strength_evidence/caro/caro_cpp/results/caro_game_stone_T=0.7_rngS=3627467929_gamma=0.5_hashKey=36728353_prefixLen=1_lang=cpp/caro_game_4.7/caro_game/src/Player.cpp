#include "Player.h"

Player::Player() = default;

Player::~Player() = default;

void Player::place_mark(int position) {
    marks_.push_back(position);
}

const std::vector<int>& Player::get_marks() const {
    return marks_;
}