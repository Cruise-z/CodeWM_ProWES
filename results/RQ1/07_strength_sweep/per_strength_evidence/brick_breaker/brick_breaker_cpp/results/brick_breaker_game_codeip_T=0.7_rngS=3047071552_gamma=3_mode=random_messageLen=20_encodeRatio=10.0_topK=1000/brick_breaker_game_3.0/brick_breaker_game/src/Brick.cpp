#include "Brick.h"
#include <string>

// Default constructor initializes brick at origin with default dimensions and undestroyed state
Brick::Brick(float x, float y)
    : x_(x),
      y_(y),
      width_(20.0f),
      height_(10.0f),
      destroyed_(false) {}

// Destructor
Brick::~Brick() = default;

// Check if the brick is destroyed
bool Brick::is_destroyed() const {
    return destroyed_;
}

// Destroy the brick
std::string Brick::destroy() {
    if (!destroyed_) {
        destroyed_ = true;
        return "Brick destroyed successfully";
    }
    return "Brick already destroyed";
}

// Get the current x position of the brick
float Brick::get_x() const {
    return x_;
}

// Get the current y position of the brick
float Brick::get_y() const {
    return y_;
}

// Set the x position of the brick
void Brick::set_x(float x) {
    x_ = x;
}

// Set the y position of the brick
void Brick::set_y(float y) {
    y_ = y;
}

// Get the width of the brick
float Brick::get_width() const {
    return width_;
}

// Get the height of the brick
float Brick::get_height() const {
    return height_;
}