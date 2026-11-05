#include "Pipe.h"

// Constructor initializes pipe properties
Pipe::Pipe(float x, float y_top, float gap) 
    : x_(x),
      y_top_(y_top),
      y_bottom_(y_top + gap),
      width_(50.0f),     // Default pipe width
      gap_(gap),
      speed_(3.0f) {      // Default pipe speed
}

// Move method updates the pipe's x position to simulate movement
void Pipe::move() {
    x_ -= speed_;  // Move pipe leftward
}

// Generate method resets the pipe to a new position
void Pipe::generate(float x, float y_top, float gap) {
    x_ = x;
    y_top_ = y_top;
    y_bottom_ = y_top + gap;
    gap_ = gap;
}

// Get the current x position of the pipe
float Pipe::getX() const {
    return x_;
}

// Get the top y position of the pipe
float Pipe::getYTop() const {
    return y_top_;
}

// Get the bottom y position of the pipe
float Pipe::getYBottom() const {
    return y_bottom_;
}

// Get the width of the pipe
float Pipe::getWidth() const {
    return width_;
}

// Get the gap size between pipes
float Pipe::getGap() const {
    return gap_;
}

// Get the speed of the pipe movement
float Pipe::getSpeed() const {
    return speed_;
}