#include "Paddle.h"
#include <algorithm>

Paddle::Paddle(float x, float y, float w, float h, float s)
    : position(x, y), width(w), height(h), speed(s) {}

void Paddle::move(int direction) {
    // Move paddle left or right based on direction
    // Positive direction moves right, negative moves left
    position.first += direction * speed;
}

void Paddle::setPosition(float x, float y) {
    position.first = x;
    position.second = y;
}

std::pair<float, float> Paddle::getPosition() const {
    return position;
}

float Paddle::getWidth() const {
    return width;
}

float Paddle::getHeight() const {
    return height;
}

float Paddle::getSpeed() const {
    return speed;
}