#include "Pipe.h"

Pipe::Pipe(float x, float top_height, float bottom_height)
    : x_(x), top_height_(top_height), bottom_height_(bottom_height) {}

void Pipe::move() {
    x_ -= SPEED_;
}

void Pipe::generate(float window_height) {
    // Generate random height for top pipe (between 50 and window_height - 150)
    top_height_ = 50.0f + static_cast<float>(rand() % static_cast<int>(window_height - 200));
    
    // Bottom pipe height is remaining space minus gap (100 pixels)
    bottom_height_ = window_height - top_height_ - 100.0f;
}

bool Pipe::isOffScreen() const {
    return x_ + WIDTH_ < 0.0f;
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