#include "Tank.h"

// Constructor with default position at origin
Tank::Tank() : position{0, 0} {}

// Move tank by given offset
void Tank::move(int dx, int dy) {
    position.x += dx;
    position.y += dy;
}

// Get current position of tank
Position Tank::get_position() const {
    return position;
}