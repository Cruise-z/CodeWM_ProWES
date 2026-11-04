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
    // Simple distance-based collision detection
    float tank_x = tank.get_x();
    float tank_y = tank.get_y();
    
    // Calculate squared distance to avoid expensive sqrt operation
    float dx = x_ - tank_x;
    float dy = y_ - tank_y;
    float distance_squared = dx * dx + dy * dy;
    
    // Assume collision if distance is less than a threshold (e.g., 1.0 unit)
    const float collision_threshold_squared = 1.0f * 1.0f;
    return distance_squared <= collision_threshold_squared;
}

float Projectile::get_x() const {
    return x_;
}

float Projectile::get_y() const {
    return y_;
}