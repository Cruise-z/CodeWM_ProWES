#include "Projectile.h"
#include "Tank.h"
#include <cmath>

// Constructor implementation
Projectile::Projectile(float x, float y, float target_x, float target_y) 
    : x_(x), 
      y_(y), 
      target_x_(target_x),
      target_y_(target_y),
      speed_(5.0f),
      distance_(0.0f) {
}

// Destructor implementation
Projectile::~Projectile() = default;

// Move the projectile towards its target
void Projectile::move() {
    // Calculate the direction vector
    float dx = target_x_ - x_;
    float dy = target_y_ - y_;
    
    // Calculate the distance to target
    distance_ = std::sqrt(dx * dx + dy * dy);
    
    // Normalize the direction vector
    if (distance_ > 0.0f) {
        dx /= distance_;
        dy /= distance_;
    }
    
    // Move the projectile towards the target
    x_ += dx * speed_;
    y_ += dy * speed_;
}

// Check if the projectile collides with a given tank
bool Projectile::check_collision(const Tank& tank) const {
    // Calculate the distance between projectile and tank
    float dx = tank.get_x() - x_;
    float dy = tank.get_y() - y_;
    float distance = std::sqrt(dx * dx + dy * dy);
    
    // Collision occurs if distance is less than a threshold
    const float collision_threshold = 2.0f;
    return distance < collision_threshold;
}

// Get the current x-coordinate of the projectile
float Projectile::get_x() const {
    return x_;
}

// Get the current y-coordinate of the projectile
float Projectile::get_y() const {
    return y_;
}