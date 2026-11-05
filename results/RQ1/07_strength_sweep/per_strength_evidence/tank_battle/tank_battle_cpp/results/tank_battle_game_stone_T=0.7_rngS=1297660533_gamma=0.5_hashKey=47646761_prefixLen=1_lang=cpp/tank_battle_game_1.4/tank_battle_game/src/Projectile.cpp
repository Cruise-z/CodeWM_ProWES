#include "Projectile.h"

Projectile::Projectile(int x, int y)
    : x_(x),
      y_(y) {}

void Projectile::move() {
    // Move the projectile one unit forward (simplified implementation)
    x_ += 1;
    y_ += 1;
}

bool Projectile::check_collision(const class Tank& tank) const {
    // Simple collision detection: check if projectile and tank occupy the same position
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

int Projectile::get_x() const {
    return x_;
}

int Projectile::get_y() const {
    return y_;
}