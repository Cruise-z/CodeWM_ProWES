#include "Projectile.h"
#include "Tank.h"

Projectile::Projectile(float x, float y)
    : x_(x),
      y_(y),
      velocity_x_(1.0f),
      velocity_y_(1.0f) {}

void Projectile::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

bool Projectile::check_collision(const Tank& tank) const {
    const float tank_x = tank.get_x();
    const float tank_y = tank.get_y();
    
    // Simple distance-based collision detection
    const float dx = x_ - tank_x;
    const float dy = y_ - tank_y;
    const float distance_squared = dx * dx + dy * dy;
    
    // Assume collision if distance is less than 1 unit (arbitrary threshold)
    return distance_squared < 1.0f;
}

float Projectile::get_x() const {
    return x_;
}

float Projectile::get_y() const {
    return y_;
}