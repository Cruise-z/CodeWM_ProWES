#include "Pipe.h"
#include <cstdlib>
#include <ctime>

// Constructor implementation
Pipe::Pipe(float x, float y) 
    : x_(x),
      y_(y),
      width_(50.0f),
      gap_(150.0f) {
    // Initialize random seed
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
}

// Move method implementation - moves pipe leftward
void Pipe::move() {
    x_ -= kSpeed_;  // Move pipe leftward at constant speed
}

// Get x position getter
float Pipe::getX() const {
    return x_;
}

// Get y position getter
float Pipe::getY() const {
    return y_;
}

// Get width getter
float Pipe::getWidth() const {
    return width_;
}

// Get gap getter
float Pipe::getGap() const {
    return gap_;
}

// Check if pipe is off screen
bool Pipe::isOffScreen() const {
    return x_ + width_ < 0.0f;  // Pipe is off screen if its right edge is past left edge of screen
}

// Reset pipe position
void Pipe::reset(float new_x) {
    x_ = new_x;
    // Generate a new random y position for the gap
    y_ = static_cast<float>(std::rand() % 200) + 50.0f;  // Random y between 50 and 250
}