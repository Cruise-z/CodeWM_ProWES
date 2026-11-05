#include "Pipe.h"

Pipe::Pipe(float x, float y) 
    : x_(x), y_(y), width_(50.0f), gap_(150.0f) {}

void Pipe::move() {
    x_ -= SPEED_;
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
    return x_ + width_ < 0;
}

bool Pipe::hasPassed(float bird_x) const {
    return bird_x > x_ + width_;
}