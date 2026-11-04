#include "Pipe.h"

Pipe::Pipe(float x, float top_height, float bottom_height)
    : x_(x), top_height_(top_height), bottom_height_(bottom_height) {}

void Pipe::move() {
    x_ -= SPEED_;
}

void Pipe::generate(float window_height) {
    // Generate random height for top pipe (between 50 and window_height - 150)
    top_height_ = static_cast<float>(rand() % (static_cast<int>(window_height) - 200) + 50);
    bottom_height_ = window_height - top_height_ - 150; // Space between pipes is 150
    
    // Reset x position to right edge of screen
    x_ = 400.0f;
}

bool Pipe::isOffScreen() const {
    return x_ + WIDTH_ < 0;
}

float Pipe::getX() const {
    return x_;
}

float Pipe::getTopHeight() const {
    return top_height_;
}

float Pipe::getBottomHeight() const {
    return bottom_height_;
}

float Pipe::getWidth() const {
    return WIDTH_;
}