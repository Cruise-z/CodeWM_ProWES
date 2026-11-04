#include "Tank.h"

// Constructor with default values
explicit Tank::Tank(int x, int y) : x_(x), y_(y) {}

// Copy constructor
Tank::Tank(const Tank& other) : x_(other.x_), y_(other.y_) {}

// Assignment operator
Tank& Tank::operator=(const Tank& other) {
    if (this != &other) {
        x_ = other.x_;
        y_ = other.y_;
    }
    return *this;
}

// Move constructor
Tank::Tank(Tank&& other) noexcept : x_(other.x_), y_(other.y_) {
    other.x_ = 0;
    other.y_ = 0;
}

// Move assignment operator
Tank& Tank::operator=(Tank&& other) noexcept {
    if (this != &other) {
        x_ = other.x_;
        y_ = other.y_;
        other.x_ = 0;
        other.y_ = 0;
    }
    return *this;
}

// Move the tank to a new position
void Tank::move(int new_x, int new_y) {
    x_ = new_x;
    y_ = new_y;
}

// Fire a projectile from the tank's current position
std::unique_ptr<Projectile> Tank::fire() {
    return std::make_unique<Projectile>(x_, y_);
}

// Get the current position of the tank
int Tank::get_x() const {
    return x_;
}

// Get the current position of the tank
int Tank::get_y() const {
    return y_;
}