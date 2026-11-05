#include "Projectile.h"
#include "Tank.h"
#include <cmath>

Projectile::Projectile(float x, float y)
    : x_(x), y_(y) {}

void Projectile::move() {
    // Move the projectile forward based on its velocity
    x_ += kVelocity_;
    y_ += kVelocity_;
}

bool Projectile::check_collision(const Tank& tank) const {
    // Calculate the distance between the projectile and the tank
    float dx = x_ - tank.get_x();
    float dy = y_ - tank.get_y();
    float distance_squared = dx * dx + dy * dy;
    
    // Compare with the square of the collision radius to avoid sqrt calculation
    return distance_squared <= (kCollisionRadius_ * kCollisionRadius_);
}

float Projectile::get_x() const {
    return x_;
}

float Projectile::get_y() const {
    return y_;
}