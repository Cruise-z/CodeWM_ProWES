#include "Tank.h"
#include "Projectile.h"
#include <utility>

// Constructor with default position at origin
Tank::Tank(int x, int y) : x_position(x), y_position(y) {}

// Move constructor
Tank::Tank(Tank&& other) noexcept 
    : x_position(other.x_position), 
      y_position(other.y_position) {
    other.x_position = 0;
    other.y_position = 0;
}

// Move assignment operator
Tank& Tank::operator=(Tank&& other) noexcept {
    if (this != &other) {
        x_position = other.x_position;
        y_position = other.y_position;
        other.x_position = 0;
        other.y_position = 0;
    }
    return *this;
}

// Getters for position
int Tank::get_x() const {
    return x_position;
}

int Tank::get_y() const {
    return y_position;
}

// Move tank to new position
void Tank::move(int new_x, int new_y) {
    x_position = new_x;
    y_position = new_y;
}

// Fire a projectile from current tank position
std::unique_ptr<Projectile> Tank::fire() {
    return std::make_unique<Projectile>(x_position, y_position);
}