#include "Tank.h"
#include "Projectile.h"
#include <memory>

Tank::Tank(int x, int y) : x_(x), y_(y) {}

void Tank::move_up() {
    y_ -= kSpeed;
}

void Tank::move_down() {
    y_ += kSpeed;
}

void Tank::move_left() {
    x_ -= kSpeed;
}

void Tank::move_right() {
    x_ += kSpeed;
}

std::unique_ptr<Projectile> Tank::fire() {
    // Fire projectile from tank's current position
    return std::make_unique<Projectile>(x_, y_);
}

int Tank::get_x() const {
    return x_;
}

int Tank::get_y() const {
    return y_;
}