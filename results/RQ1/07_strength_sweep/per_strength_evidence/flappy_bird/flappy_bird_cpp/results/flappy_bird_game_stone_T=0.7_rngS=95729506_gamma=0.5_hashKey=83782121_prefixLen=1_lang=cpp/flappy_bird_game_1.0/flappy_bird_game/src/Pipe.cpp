#include "Pipe.h"

// Constructor initializes pipe properties
Pipe::Pipe(float x_pos, float y_pos) 
    : x(x_pos), 
      y(y_pos), 
      width(50.0f), 
      gap_height(150.0f), 
      speed(3.0f) {}

// Move method updates the pipe's x position to simulate movement
void Pipe::move() {
    x -= speed;
}

// Generate method resets the pipe to a new position (used when pipe goes off screen)
void Pipe::generate() {
    x = 800.0f;  // Reset to right side of screen
    y = 100.0f + static_cast<float>(rand() % 300);  // Random y position
}

// getX returns the current x position of the pipe
float Pipe::getX() const {
    return x;
}

// getY returns the current y position of the pipe
float Pipe::getY() const {
    return y;
}

// getWidth returns the width of the pipe
float Pipe::getWidth() const {
    return width;
}

// getGapHeight returns the height of the gap in the pipe
float Pipe::getGapHeight() const {
    return gap_height;
}

// getSpeed returns the speed at which the pipe moves
float Pipe::getSpeed() const {
    return speed;
}