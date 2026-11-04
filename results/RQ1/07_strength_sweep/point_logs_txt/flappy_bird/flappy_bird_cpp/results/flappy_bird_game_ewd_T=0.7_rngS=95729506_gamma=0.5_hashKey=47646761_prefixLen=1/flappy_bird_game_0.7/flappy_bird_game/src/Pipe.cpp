#include "Pipe.h"

// Constructor implementation
Pipe::Pipe() : position(0) {}

// Move method implementation
void Pipe::move() {
    position++;
}

// Generate method implementation
void Pipe::generate() {
    position = 0;
}

// Get position method implementation
int Pipe::get_position() const {
    return position;
}