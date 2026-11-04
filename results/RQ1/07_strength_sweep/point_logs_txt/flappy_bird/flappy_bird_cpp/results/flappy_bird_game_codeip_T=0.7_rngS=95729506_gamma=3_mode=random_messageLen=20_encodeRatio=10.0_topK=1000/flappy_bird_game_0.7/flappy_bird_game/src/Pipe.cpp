#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(double x_pos, double y_pos) 
    : x(x_pos), y(y_pos), width(50.0), gap(150.0) {}

// Move method implementation
void Pipe::move() {
    // Move the pipe to the left
    x -= 5.0;
}

// Get x position getter
double Pipe::getX() const {
    return x;
}

// Get y position getter
double Pipe::getY() const {
    return y;
}

// Get width getter
double Pipe::getWidth() const {
    return width;
}

// Get gap getter
double Pipe::getGap() const {
    return gap;
}

// Check if pipe is off screen
bool Pipe::isOffScreen() const {
    // Assuming screen width is 800, pipe is off screen when x position is less than negative width
    return x < -width;
}