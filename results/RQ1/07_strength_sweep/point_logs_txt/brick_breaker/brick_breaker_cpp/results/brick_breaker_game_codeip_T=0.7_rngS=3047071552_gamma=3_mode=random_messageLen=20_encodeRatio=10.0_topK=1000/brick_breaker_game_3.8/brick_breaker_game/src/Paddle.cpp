#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(double startX, double startY, double paddleWidth, double paddleHeight, double paddleSpeed)
    : x(startX), y(startY), width(paddleWidth), height(paddleHeight), speed(paddleSpeed) {}

// Move the paddle to the left
void Paddle::moveLeft() {
    x -= speed;
}

// Move the paddle to the right
void Paddle::moveRight() {
    x += speed;
}

// Set the position of the paddle
void Paddle::setPosition(double newX, double newY) {
    x = newX;
    y = newY;
}

// Get the current X position of the paddle
double Paddle::getX() const {
    return x;
}

// Get the current Y position of the paddle
double Paddle::getY() const {
    return y;
}

// Get the width of the paddle
double Paddle::getWidth() const {
    return width;
}

// Get the height of the paddle
double Paddle::getHeight() const {
    return height;
}

// Get the speed of the paddle
double Paddle::getSpeed() const {
    return speed;
}