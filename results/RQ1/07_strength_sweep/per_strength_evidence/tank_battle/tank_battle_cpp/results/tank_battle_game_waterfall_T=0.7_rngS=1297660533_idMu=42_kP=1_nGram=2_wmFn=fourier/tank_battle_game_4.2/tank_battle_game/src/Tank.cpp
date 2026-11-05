#include "Tank.h"

Tank::Tank() : position_({0, 0}) {}

std::pair<int, int> Tank::get_position() const {
    return position_;
}

void Tank::set_position(std::pair<int, int> position) {
    position_ = position;
}

void Tank::move_right() {
    position_.first += 1;
}

void Tank::move_left() {
    position_.first -= 1;
}

void Tank::move_up() {
    position_.second += 1;
}

void Tank::move_down() {
    position_.second -= 1;
}