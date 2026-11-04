#include "Projectile.h"

// Constructor with default values
Projectile::Projectile(int x, int y) : x_(x), y_(y) {}

// Copy constructor
Projectile::Projectile(const Projectile& other) : x_(other.x_), y_(other.y_) {}

// Assignment operator
Projectile& Projectile::operator=(const Projectile& other) {
    if (this != &other) {
        x_ = other.x_;
        y_ = other.y_;
    }
    return *this;
}

// Move constructor
Projectile::Projectile(Projectile&& other) noexcept : x_(other.x_), y_(other.y_) {
    other.x_ = 0;
    other.y_ = 0;
}

// Move assignment operator
Projectile& Projectile::operator=(Projectile&& other) noexcept {
    if (this != &other) {
        x_ = other.x_;
        y_ = other.y_;
        other.x_ = 0;
        other.y_ = 0;
    }
    return *this;
}

// Move the projectile to a new position
void Projectile::move(int new_x, int new_y) {
    x_ = new_x;
    y_ = new_y;
}

// Get the current position of the projectile
int Projectile::get_x() const {
    return x_;
}

// Get the current position of the projectile
int Projectile::get_y() const {
    return y_;
}

// Check if this projectile collides with another projectile
bool Projectile::check_collision(const Projectile& other) const {
    return (x_ == other.x_) && (y_ == other.y_);
}