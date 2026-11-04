#include "Paddle.h"
#include <algorithm>

Paddle::Paddle(float x, float y, float w, float h, float s)
    : position(x, y), width(w), height(h), speed(s) {}

void Paddle::move(float dx, float dy) {
    position.first += dx * speed;
    position.second += dy * speed;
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