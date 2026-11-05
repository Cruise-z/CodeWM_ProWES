#include "Tank.h"
#include "Projectile.h"
#include <memory>

Tank::Tank(int x, int y) : x_(x), y_(y) {}

void Tank::move(int new_x, int new_y) {
    x_ = new_x;
    y_ = new_y;
}

std::unique_ptr<Projectile> Tank::fire(int target_x, int target_y) {
    return std::make_unique<Projectile>(x_, y_, target_x, target_y);
}

int Tank::get_x() const {
    return x_;
}

int Tank::get_y() const {
    return y_;
}