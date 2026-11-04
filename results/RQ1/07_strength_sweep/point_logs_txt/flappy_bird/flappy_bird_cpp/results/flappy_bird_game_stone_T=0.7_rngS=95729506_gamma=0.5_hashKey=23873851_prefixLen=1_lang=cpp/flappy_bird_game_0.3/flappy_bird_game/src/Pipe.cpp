#include "Pipe.h"
#include <cstdlib>
#include <ctime>

Pipe::Pipe(float x, float y) 
    : x_(x),
      y_(y),
      width_(50.0f),
      gap_(150.0f) {
    // Seed random number generator
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
}

void Pipe::move() {
    x_ -= kSpeed_;
}

float Pipe::getX() const {
    return x_;
}

float Pipe::getY() const {
    return y_;
}

float Pipe::getWidth() const {
    return width_;
}

float Pipe::getGap() const {
    return gap_;
}

bool Pipe::isOffScreen() const {
    return x_ + width_ < 0.0f;
}

void Pipe::reset(float new_x) {
    x_ = new_x;
    // Generate a random y position for the gap
    y_ = static_cast<float>(std::rand() % 200) + 50.0f;  // Random y between 50 and 250
}