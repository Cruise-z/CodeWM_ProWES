#include "Brick.h"
#include <utility>

// Default constructor initializes brick at origin with default dimensions and not destroyed
Brick::Brick() 
    : position_(std::make_pair(0, 0)), 
      width_(60), 
      height_(20),
      destroyed_(false) {}

// Set the brick's position
void Brick::setPosition(int x, int y) {
    position_ = std::make_pair(x, y);
}

// Set the brick's dimensions
void Brick::setDimensions(int width, int height) {
    width_ = width;
    height_ = height;
}

// Mark the brick as destroyed
void Brick::destroy() {
    destroyed_ = true;
}

// Get the brick's current position
std::pair<int, int> Brick::getPosition() const {
    return position_;
}

// Get the brick's width
int Brick::getWidth() const {
    return width_;
}

// Get the brick's height
int Brick::getHeight() const {
    return height_;
}

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}