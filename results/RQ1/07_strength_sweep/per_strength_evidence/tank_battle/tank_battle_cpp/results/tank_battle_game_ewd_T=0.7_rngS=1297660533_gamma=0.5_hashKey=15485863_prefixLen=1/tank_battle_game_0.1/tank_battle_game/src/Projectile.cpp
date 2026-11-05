#include "Projectile.h"
#include "Tank.h"
#include <cmath>

Projectile::Projectile(float x, float y) : x_(x), y_(y) {}

void Projectile::move(float x, float y) {
    x_ = x;
    y_ = y;
}

void Projectile::move_by(float dx, float dy) {
    x_ += dx;
    y_ += dy;
}

bool Projectile::check_collision(const Tank& tank) const {
    const float tank_x = tank.get_x();
    const float tank_y = tank.get_y();
    
    // Calculate distance between projectile and tank
    const float dx = x_ - tank_x;
    const float dy = y_ - tank_y;
    const float distance_squared = dx * dx + dy * dy;
    
    // Assume collision if distance is less than 1 unit (arbitrary threshold)
    const float collision_threshold_squared = 1.0f * 1.0f;
    
    return distance_squared <= collision_threshold_squared;
}

float Projectile::get_x() const {
    return x_;
}

float Projectile::get_y() const {
    return y_;
}