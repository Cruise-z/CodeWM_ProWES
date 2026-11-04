#include "Pipe.h"

// Constructor initializes the pipe with given x and y positions
Pipe::Pipe(float x, float y) 
    : x_(x), 
      y_(y), 
      width_(50.0f), 
      gap_(150.0f) {}

// Moves the pipe to the left by the defined speed
void Pipe::move() {
    x_ -= SPEED_;
}

// Generates a new pipe at the specified position
void Pipe::generate(float x, float y) {
    x_ = x;
    y_ = y;
}

// Returns the current x position of the pipe
float Pipe::getX() const {
    return x_;
}

// Returns the current y position of the pipe
float Pipe::getY() const {
    return y_;
}

// Returns the width of the pipe
float Pipe::getWidth() const {
    return width_;
}

// Returns the gap size of the pipe
float Pipe::getGap() const {
    return gap_;
}

// Checks if the pipe has moved off the screen (to the left)
bool Pipe::isOffScreen() const {
    return x_ + width_ < 0.0f;
}