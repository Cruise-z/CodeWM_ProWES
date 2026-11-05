#include "Projectile.h"
#include "Tank.h"
#include <cmath>

Projectile::Projectile(int start_x, int start_y, int target_x, int target_y)
    : start_x_(start_x),
      start_y_(start_y),
      target_x_(target_x),
      target_y_(target_y),
      current_x_(start_x),
      current_y_(start_y) {}

void Projectile::move() {
    // Calculate distance to target
    int dx = target_x_ - current_x_;
    int dy = target_y_ - current_y_;
    
    // Calculate distance squared (avoiding sqrt for performance)
    long long distance_squared = static_cast<long long>(dx) * dx + static_cast<long long>(dy) * dy;
    
    // If we've reached or passed the target, stop moving
    if (distance_squared <= static_cast<long long>(SPEED) * SPEED) {
        current_x_ = target_x_;
        current_y_ = target_y_;
        return;
    }
    
    // Normalize direction vector
    double distance = std::sqrt(distance_squared);
    double normalized_dx = static_cast<double>(dx) / distance;
    double normalized_dy = static_cast<double>(dy) / distance;
    
    // Move by speed
    current_x_ += static_cast<int>(normalized_dx * SPEED);
    current_y_ += static_cast<int>(normalized_dy * SPEED);
}

bool Projectile::is_at_target() const {
    return (current_x_ == target_x_ && current_y_ == target_y_);
}

bool Projectile::check_collision(const Tank& tank) const {
    int tank_x = tank.get_x();
    int tank_y = tank.get_y();
    
    // Simple point-in-point collision detection
    return (current_x_ == tank_x && current_y_ == tank_y);
}

std::pair<int, int> Projectile::get_position() const {
    return std::make_pair(current_x_, current_y_);
}

std::pair<int, int> Projectile::get_target() const {
    return std::make_pair(target_x_, target_y_);
}