#include "Projectile.h"

Projectile::Projectile(float x, float y, float dx, float dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

Projectile::~Projectile() = default;

void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

float Projectile::get_x() const {
    return x_;
}

float Projectile::get_y() const {
    return y_;
}

bool Projectile::check_collision(float target_x, float target_y, float target_radius) const {
    // Calculate distance squared between projectile and target
    float dx = x_ - target_x;
    float dy = y_ - target_y;
    float distance_squared = dx * dx + dy * dy;
    
    // Calculate radius squared
    float radius_squared = target_radius * target_radius;
    
    // Collision occurs if distance squared is less than or equal to radius squared
    return distance_squared <= radius_squared;
}