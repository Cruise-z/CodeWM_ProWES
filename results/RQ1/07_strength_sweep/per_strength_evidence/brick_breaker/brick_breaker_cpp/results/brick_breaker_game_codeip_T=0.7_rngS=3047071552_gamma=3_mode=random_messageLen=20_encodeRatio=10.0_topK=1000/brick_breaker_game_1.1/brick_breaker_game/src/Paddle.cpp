#include "Paddle.h"
#include <utility>

// Default constructor initializes paddle at center with default dimensions
Paddle::Paddle() 
    : position_(std::make_pair(0, 0)), 
      width_(60), 
      height_(10) {}

// Move the paddle left by decreasing its x position
void Paddle::moveLeft() {
    position_.first -= 10;
}

// Move the paddle right by increasing its x position
void Paddle::moveRight() {
    position_.first += 10;
}

// Set the paddle's position
void Paddle::setPosition(int x, int y) {
    position_ = std::make_pair(x, y);
}

// Get the paddle's current position
std::pair<int, int> Paddle::getPosition() const {
    return position_;
}

// Get the paddle's width
int Paddle::getWidth() const {
    return width_;
}

// Get the paddle's height
int Paddle::getHeight() const {
    return height_;
}