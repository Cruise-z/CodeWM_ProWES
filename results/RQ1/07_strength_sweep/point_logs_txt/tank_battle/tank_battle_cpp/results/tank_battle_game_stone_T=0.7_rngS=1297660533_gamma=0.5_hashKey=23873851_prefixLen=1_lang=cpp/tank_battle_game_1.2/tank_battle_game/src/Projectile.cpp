#include "Projectile.h"
#include "Tank.h"
#include <cmath>

// Constructor implementation
Projectile::Projectile(float x, float y, float target_x, float target_y) 
    : x_(x), 
      y_(y), 
      target_x_(target_x),
      target_y_(target_y),
      speed_(5.0f) {
    
    // Calculate distance to target
    dx_ = target_x_ - x_;
    dy_ = target_y_ - y_;
    distance_ = std::sqrt(dx_ * dx_ + dy_ * dy_);
    
    // Normalize direction vector
    if (distance_ > 0) {
        dx_ /= distance_;
        dy_ /= distance_;
    }
}

// Destructor implementation
Projectile::~Projectile() = default;

// Move the projectile towards its target
void Projectile::move() {
    // Update position based on direction and speed
    x_ += dx_ * speed_;
    y_ += dy_ * speed_;
    
    // Update distance to target
    distance_ = std::sqrt((target_x_ - x_) * (target_x_ - x_) + (target_y_ - y_) * (target_y_ - y_));
}

// Check if the projectile collides with a given tank
bool Projectile::check_collision(const Tank& tank) const {
    // Simple distance-based collision detection
    float tank_x = tank.get_x();
    float tank_y = tank.get_y();
    
    // Calculate distance between projectile and tank
    float dx = x_ - tank_x;
    float dy = y_ - tank_y;
    float distance = std::sqrt(dx * dx + dy * dy);
    
    // Collision occurs if distance is less than a threshold (e.g., 1.0 unit)
    return distance < 1.0f;
}

// Get the current X coordinate of the projectile
float Projectile::get_x() const {
    return x_;
}

// Get the current Y coordinate of the projectile
float Projectile::get_y() const {
    return y_;
}