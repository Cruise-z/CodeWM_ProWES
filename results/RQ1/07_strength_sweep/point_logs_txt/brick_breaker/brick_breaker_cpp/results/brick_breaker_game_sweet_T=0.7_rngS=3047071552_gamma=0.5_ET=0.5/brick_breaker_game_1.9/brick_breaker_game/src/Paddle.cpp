#include "Paddle.h"
#include <utility>

Paddle::Paddle() 
    : position_(std::make_pair(350, 580)) {  // Centered at bottom of screen (assuming 800x600)
}

Paddle::~Paddle() = default;

void Paddle::moveLeft() {
    position_.first -= 10;  // Move left by 10 pixels
}

void Paddle::moveRight() {
    position_.first += 10;  // Move right by 10 pixels
}

std::pair<int, int> Paddle::getPosition() const {
    return position_;
}

void Paddle::setPosition(int x, int y) {
    position_.first = x;
    position_.second = y;
}

int Paddle::getWidth() const {
    return WIDTH_;
}

int Paddle::getHeight() const {
    return HEIGHT_;
}