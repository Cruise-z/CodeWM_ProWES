#include "Projectile.h"
#include <iostream>

Projectile::Projectile(int x, int y) 
    : x_(x), 
      y_(y), 
      velocity_x_(5), 
      velocity_y_(0), 
      is_active_(true) {
    std::cout << "Projectile created at position (" << x_ << ", " << y_ << ")" << std::endl;
}

Projectile::~Projectile() {
    std::cout << "Projectile destroyed" << std::endl;
}

void Projectile::move() {
    if (is_active_) {
        // Update position based on velocity
        x_ += velocity_x_;
        y_ += velocity_y_;
        std::cout << "Projectile moved to position (" << x_ << ", " << y_ << ")" << std::endl;
    }
}

bool Projectile::check_collision() {
    // Simple collision detection - if projectile goes off screen, consider it a hit
    // In a real game, this would check against tanks or other obstacles
    if (x_ > 100 || x_ < 0 || y_ > 100 || y_ < 0) {
        is_active_ = false;
        std::cout << "Projectile collision detected" << std::endl;
        return true;
    }
    return false;
}

int Projectile::get_x() const {
    return x_;
}

int Projectile::get_y() const {
    return y_;
}