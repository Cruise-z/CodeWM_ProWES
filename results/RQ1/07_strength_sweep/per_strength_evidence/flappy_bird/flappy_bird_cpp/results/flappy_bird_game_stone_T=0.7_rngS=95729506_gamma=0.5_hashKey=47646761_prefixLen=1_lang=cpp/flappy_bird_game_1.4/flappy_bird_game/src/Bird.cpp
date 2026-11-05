#include "Bird.h"

// Constructor implementation
Bird::Bird() : position_(0) {}

// Flap action increases bird's position
void Bird::flap() {
    position_++;
}

// Fall action decreases bird's position
void Bird::fall() {
    position_--;
}

// Get current bird position
int Bird::get_position() const {
    return position_;
}