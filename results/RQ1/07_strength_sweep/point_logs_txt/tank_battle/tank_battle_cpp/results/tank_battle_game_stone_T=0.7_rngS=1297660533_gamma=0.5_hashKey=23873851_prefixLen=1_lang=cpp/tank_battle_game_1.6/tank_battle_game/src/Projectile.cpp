#include "Projectile.h"
#include "Tank.h"
#include <cmath>

// Constructor implementation
Projectile::Projectile(float start_x, float start_y, float target_x, float target_y)
    : x_(start_x),
      y_(start_y),
      target_x_(target_x),
      target_y_(target_y),
      speed_(5.0f),
      distance_(0.0f),
      max_distance_(100.0f) {}

// Destructor implementation
Projectile::~Projectile() = default;

// Move the projectile along its trajectory
void Projectile::move() {
    // Calculate direction vector
    float dx = target_x_ - x_;
    float dy = target_y_ - y_;
    
    // Calculate distance to target
    float distance_to_target = std::sqrt(dx * dx + dy * dy);
    
    // Normalize direction vector
    if (distance_to_target > 0.0f) {
        dx /= distance_to_target;
        dy /= distance_to_target;
    }
    
    // Move projectile
    x_ += dx * speed_;
    y_ += dy * speed_;
    
    // Update distance traveled
    distance_ += speed_;
}

// Check if the projectile collides with a tank
bool Projectile::check_collision(const Tank& tank) const {
    // Calculate distance between projectile and tank
    float dx = x_ - tank.get_x();
    float dy = y_ - tank.get_y();
    float distance = std::sqrt(dx * dx + dy * dy);
    
    // Collision occurs if distance is less than a threshold
    const float collision_threshold = 5.0f;
    return distance <= collision_threshold;
}

// Get the current X coordinate of the projectile
float Projectile::get_x() const {
    return x_;
}

// Get the current Y coordinate of the projectile
float Projectile::get_y() const {
    return y_;
}