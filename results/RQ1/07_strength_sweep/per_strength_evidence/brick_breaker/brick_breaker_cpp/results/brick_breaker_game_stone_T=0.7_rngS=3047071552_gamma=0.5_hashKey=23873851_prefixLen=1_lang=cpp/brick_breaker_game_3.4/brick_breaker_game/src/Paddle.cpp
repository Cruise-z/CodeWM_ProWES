#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(float x, float y, float width, float height, float speed)
    : x(x), y(y), width(width), height(height), speed(speed) {}

// Move the paddle to the left
void Paddle::moveLeft() {
    x -= speed;
}

// Move the paddle to the right
void Paddle::moveRight() {
    x += speed;
}

// Set the position of the paddle
void Paddle::setPosition(float x, float y) {
    this->x = x;
    this->y = y;
}

// Get the current x position of the paddle
float Paddle::getX() const {
    return x;
}

// Get the current y position of the paddle
float Paddle::getY() const {
    return y;
}

// Get the width of the paddle
float Paddle::getWidth() const {
    return width;
}

// Get the height of the paddle
float Paddle::getHeight() const {
    return height;
}

// Set the speed of the paddle
void Paddle::setSpeed(float speed) {
    this->speed = speed;
}

// Get the current speed of the paddle
float Paddle::getSpeed() const {
    return speed;
}