#include "Pipe.h"
#include <cstdlib>
#include <ctime>

// Constructor implementation
Pipe::Pipe(float x, float y) 
    : x_(x), y_(y), width_(50.0f), gap_(150.0f) {
    // Initialize random seed
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
}

// Move method implementation - moves the pipe leftward
void Pipe::move() {
    x_ -= kSpeed_;
}

// Get the current x position of the pipe
float Pipe::getX() const {
    return x_;
}

// Get the current y position of the pipe
float Pipe::getY() const {
    return y_;
}

// Get the width of the pipe
float Pipe::getWidth() const {
    return width_;
}

// Get the gap size of the pipe
float Pipe::getGap() const {
    return gap_;
}

// Check if the pipe is off screen
bool Pipe::isOffScreen() const {
    return x_ + width_ < 0.0f;
}

// Reset the pipe to a new x position
void Pipe::reset(float new_x) {
    x_ = new_x;
    // Generate a new random y position for the pipe
    y_ = static_cast<float>(std::rand() % 300) + 50.0f;  // Random y between 50 and 350
}