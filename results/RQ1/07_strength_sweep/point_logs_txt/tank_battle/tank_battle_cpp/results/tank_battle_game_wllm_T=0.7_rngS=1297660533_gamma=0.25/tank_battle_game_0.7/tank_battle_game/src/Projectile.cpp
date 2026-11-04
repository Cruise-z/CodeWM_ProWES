#include "Projectile.h"
#include "Tank.h"
#include <cmath>

Projectile::Projectile(float x, float y) : x_(x), y_(y) {}

void Projectile::move(float dx, float dy) {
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
    
    // Assume tank has a radius of 1.0 for collision detection
    const float tank_radius = 1.0f;
    const float collision_threshold = tank_radius * tank_radius;
    
    return distance_squared <= collision_threshold;
}

float Projectile::get_x() const {
    return x_;
}

float Projectile::get_y() const {
    return y_;
}