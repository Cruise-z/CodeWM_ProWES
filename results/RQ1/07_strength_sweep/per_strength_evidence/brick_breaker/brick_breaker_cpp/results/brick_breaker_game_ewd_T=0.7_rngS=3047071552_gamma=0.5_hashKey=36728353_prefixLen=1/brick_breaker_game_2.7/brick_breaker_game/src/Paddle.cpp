#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(float x, float y, float w, float h, float s)
    : position(x, y), width(w), height(h), speed(s) {}

// Move the paddle left or right
void Paddle::move(int direction) {
    // direction > 0 means move right, direction < 0 means move left
    if (direction > 0) {
        position.first += speed;
    } else if (direction < 0) {
        position.first -= speed;
    }
}

// Set the position of the paddle
void Paddle::setPosition(float x, float y) {
    position.first = x;
    position.second = y;
}

// Get the current position of the paddle
std::pair<float, float> Paddle::getPosition() const {
    return position;
}

// Get the width of the paddle
float Paddle::getWidth() const {
    return width;
}

// Get the height of the paddle
float Paddle::getHeight() const {
    return height;
}

// Get the speed of the paddle
float Paddle::getSpeed() const {
    return speed;
}