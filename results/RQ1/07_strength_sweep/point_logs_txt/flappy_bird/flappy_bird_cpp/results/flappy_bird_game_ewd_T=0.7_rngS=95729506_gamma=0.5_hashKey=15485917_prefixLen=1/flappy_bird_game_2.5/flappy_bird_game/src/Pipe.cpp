#include "Pipe.h"
#include <cstdlib>
#include <ctime>

// Constructor implementation with default values
Pipe::Pipe(double x, double y, double gap, double width, double speed) 
    : x_(x), y_(y), gap_(gap), width_(width), speed_(speed) {
    // Initialize random seed
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
}

// Move the pipe leftward
void Pipe::move() {
    x_ -= speed_;
}

// Generate a new pipe at a given x position with random y position
void Pipe::generate(double x) {
    x_ = x;
    // Generate a random y position for the top pipe's top edge
    // Ensuring enough space for the gap and some margin
    y_ = static_cast<double>(std::rand() % 200) + 50.0;  // Random between 50 and 250
}

// Getters
double Pipe::getX() const {
    return x_;
}

double Pipe::getY() const {
    return y_;
}

double Pipe::getGap() const {
    return gap_;
}

double Pipe::getWidth() const {
    return width_;
}

double Pipe::getSpeed() const {
    return speed_;
}

// Check if the pipe has moved off-screen (left side)
bool Pipe::isOffScreen() const {
    return x_ + width_ < 0;
}

// Check if bird passed through the pipe (for scoring)
bool Pipe::isPassed(double bird_x) const {
    return bird_x > x_ + width_;
}