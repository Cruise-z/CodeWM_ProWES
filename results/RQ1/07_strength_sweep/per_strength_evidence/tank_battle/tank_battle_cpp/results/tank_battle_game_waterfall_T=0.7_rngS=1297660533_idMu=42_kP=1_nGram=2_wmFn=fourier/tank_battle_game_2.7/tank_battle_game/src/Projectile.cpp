#include "Projectile.h"

Projectile::Projectile(int x, int y) : x_(x), y_(y) {}

void Projectile::move(int new_x, int new_y) {
    x_ = new_x;
    y_ = new_y;
}

int Projectile::get_x() const {
    return x_;
}

int Projectile::get_y() const {
    return y_;
}

bool Projectile::check_collision(const Projectile& other) const {
    return (x_ == other.x_) && (y_ == other.y_);
}