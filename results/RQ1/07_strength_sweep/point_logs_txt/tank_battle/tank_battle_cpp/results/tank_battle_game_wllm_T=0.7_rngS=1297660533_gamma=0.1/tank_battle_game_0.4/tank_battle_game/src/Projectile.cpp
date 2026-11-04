#include "Projectile.h"
#include "Tank.h"

Projectile::Projectile(float x, float y)
    : x_(x),
      y_(y) {}

void Projectile::move(float dx, float dy) {
    x_ += dx;
    y_ += dy;
}

bool Projectile::check_collision(const Tank& tank) const {
    // Simple collision detection: check if projectile is at the same position as tank
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

float Projectile::get_x() const {
    return x_;
}

float Projectile::get_y() const {
    return y_;
}