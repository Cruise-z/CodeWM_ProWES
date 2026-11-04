#include "Pipe.h"

// Constructor initializes pipe at default position
Pipe::Pipe() : position_x(800.0), position_y(0.0) {}

// Move the pipe to the left (simulate game scrolling)
void Pipe::move() {
    position_x -= SPEED;
}

// Generate a new pipe at a random Y position
void Pipe::generate() {
    // In a real implementation, this would set a random Y position
    // For simplicity, we'll just reset to default position
    position_x = 800.0;
    position_y = 0.0;  // This could be randomized in a full implementation
}

// Get current X position of the pipe
double Pipe::getPosition() const {
    return position_x;
}

// Get current Y position of the pipe
double Pipe::getYPosition() const {
    return position_y;
}

// Get the speed of the pipe movement
double Pipe::getSpeed() {
    return SPEED;
}

// Get the width of the pipe
double Pipe::getWidth() {
    return WIDTH;
}

// Get the gap size between top and bottom pipes
double Pipe::getGap() {
    return GAP;
}