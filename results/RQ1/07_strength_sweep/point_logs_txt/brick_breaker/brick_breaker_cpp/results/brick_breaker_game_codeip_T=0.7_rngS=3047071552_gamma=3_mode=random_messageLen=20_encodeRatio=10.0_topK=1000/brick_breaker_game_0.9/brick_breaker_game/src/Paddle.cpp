#include "Paddle.h"

Paddle::Paddle()
    : x_(350),      // Center of screen (assuming 800px wide, paddle width 100px)
      y_(550),      // Bottom center of screen (assuming 600px high)
      width_(100),  // Default paddle width
      height_(20) {  // Default paddle height
}

void Paddle::moveRight() {
    x_ += 10;  // Move right by 10 pixels
}

void Paddle::moveLeft() {
    x_ -= 10;  // Move left by 10 pixels
}

int Paddle::getPositionX() const {
    return x_;
}

int Paddle::getPositionY() const {
    return y_;
}

void Paddle::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

int Paddle::getWidth() const {
    return width_;
}

int Paddle::getHeight() const {
    return height_;
}