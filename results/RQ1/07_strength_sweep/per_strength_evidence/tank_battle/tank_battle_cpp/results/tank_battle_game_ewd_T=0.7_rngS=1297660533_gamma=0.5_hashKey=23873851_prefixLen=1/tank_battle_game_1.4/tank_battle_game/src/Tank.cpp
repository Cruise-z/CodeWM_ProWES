#include "Tank.h"

Tank::Tank() : x_(0), y_(0), speed_(5) {}

void Tank::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

void Tank::fire() {
    // Implementation for firing a projectile
    // This could create a new projectile object or trigger projectile creation elsewhere
}

int Tank::get_x() const {
    return x_;
}

int Tank::get_y() const {
    return y_;
}

int Tank::get_speed() const {
    return speed_;
}