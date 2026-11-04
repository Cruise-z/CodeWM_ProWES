#include "Tank.h"

Tank::Tank() : x_(0.0f), y_(0.0f), angle_(0.0f) {
    // Default constructor initializes tank at origin with no rotation
}

Tank::Tank(float x, float y) : x_(x), y_(y), angle_(0.0f) {
    // Constructor with initial position
}

void Tank::move() {
    // Simplified movement: move forward by a fixed distance in current direction
    const float move_distance = 1.0f;
    x_ += move_distance * cos(angle_ * 3.14159f / 180.0f);
    y_ += move_distance * sin(angle_ * 3.14159f / 180.0f);
}

Projectile Tank::fire() const {
    // Create a projectile at the tank's position with velocity in the tank's direction
    const float projectile_speed = 2.0f;
    float vel_x = projectile_speed * cos(angle_ * 3.14159f / 180.0f);
    float vel_y = projectile_speed * sin(angle_ * 3.14159f / 180.0f);
    
    return Projectile(x_, y_, vel_x, vel_y);
}

float Tank::get_x() const {
    return x_;
}

float Tank::get_y() const {
    return y_;
}