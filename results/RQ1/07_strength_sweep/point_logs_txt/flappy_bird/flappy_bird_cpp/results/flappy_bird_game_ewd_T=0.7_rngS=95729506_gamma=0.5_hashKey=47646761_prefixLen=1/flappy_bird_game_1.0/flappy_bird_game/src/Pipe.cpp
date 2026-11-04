#include "Pipe.h"

// Constructor implementation
Pipe::Pipe() : position(0) {}

// Move pipe to the left (decrease position)
void Pipe::move() {
    position--;
}

// Generate a new pipe at starting position
void Pipe::generate() {
    position = 0;
}

// Get current pipe position
int Pipe::get_position() const {
    return position;
}