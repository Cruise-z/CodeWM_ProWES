#include "Projectile.h"

Projectile::Projectile() 
    : x_(0.0f), y_(0.0f), dx_(0.0f), dy_(0.0f) {}

Projectile::Projectile(float x, float y, float dx, float dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

bool Projectile::check_collision(const Projectile& other) const {
    return (x_ == other.x_) && (y_ == other.y_);
}

float Projectile::get_x() const {
    return x_;
}

float Projectile::get_y() const {
    return y_;
}