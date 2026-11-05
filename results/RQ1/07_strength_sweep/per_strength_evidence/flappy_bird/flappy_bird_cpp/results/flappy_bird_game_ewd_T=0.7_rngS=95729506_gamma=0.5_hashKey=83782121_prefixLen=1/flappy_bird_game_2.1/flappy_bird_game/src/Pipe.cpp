#include "Pipe.h"

// Constructor initializes the pipe with given x and y positions
Pipe::Pipe(double x, double y) : x_(x), y_(y) {}

// Destructor
Pipe::~Pipe() = default;

// Move method updates the pipe's x position to simulate movement
void Pipe::move() {
    x_ -= kSpeed_;
}

// Generate method resets the pipe's position to create a new pipe
void Pipe::generate(double x, double y) {
    x_ = x;
    y_ = y;
}

// getX returns the current x position of the pipe
double Pipe::getX() const {
    return x_;
}

// getY returns the current y position of the pipe
double Pipe::getY() const {
    return y_;
}