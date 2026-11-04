#include "Pipe.h"
#include <cstdlib>
#include <ctime>

// Constructor implementation
Pipe::Pipe(float x, float y, float width, float gap) 
    : x_(x),
      y_(y),
      width_(width),
      gap_(gap) {
    // Initialize random seed
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
}

// Move method implementation
void Pipe::move() {
    // Move pipe to the left at constant speed
    x_ -= kSpeed_;
}

// Generate method implementation
void Pipe::generate(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get x coordinate getter
float Pipe::getX() const {
    return x_;
}

// Get y coordinate getter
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
    // Assuming screen width is 800 pixels, pipe is off screen when it goes beyond -width_
    return x_ < -width_;
}