#include "Tank.h"

Tank::Tank() : position_{0.0f, 0.0f} {}

Tank::~Tank() = default;

void Tank::move(float x, float y) {
    position_.x = x;
    position_.y = y;
}

Position Tank::get_position() const {
    return position_;
}

Position Tank::fire() {
    return position_;
}