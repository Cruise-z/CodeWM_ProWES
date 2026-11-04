#include "Bird.h"

// Constructor implementation
Bird::Bird() : position(0) {}

// Flap method implementation
void Bird::flap() {
    // In a real implementation, this would increase the bird's velocity or position
    // For this simple example, we'll just increase the position
    position += 10;
}

// Fall method implementation
void Bird::fall() {
    // In a real implementation, this would decrease the bird's velocity or position
    // For this simple example, we'll just decrease the position
    position -= 1;
}

// Get position method implementation
int Bird::get_position() const {
    return position;
}