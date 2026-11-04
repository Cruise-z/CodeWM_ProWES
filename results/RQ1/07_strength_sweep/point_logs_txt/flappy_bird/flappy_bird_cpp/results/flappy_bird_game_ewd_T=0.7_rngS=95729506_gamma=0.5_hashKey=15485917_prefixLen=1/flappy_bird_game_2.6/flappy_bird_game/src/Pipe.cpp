#include "Pipe.h"

// Constructor implementation
Pipe::Pipe() 
    : x_position(800.0), top_height(0.0), bottom_height(0.0), passed(false) {}

// Move method implementation
void Pipe::move() {
    // Move the pipe to the left
    x_position -= 3.0;
}

// Generate method implementation
void Pipe::generate(double window_width) {
    // Set the x position to the right edge of the screen
    x_position = window_width;
    
    // Generate random heights for top and bottom pipes
    // Assuming screen height is 600 pixels for reference
    top_height = 100.0 + (rand() % 300);  // Random height between 100 and 400
    bottom_height = 600.0 - top_height - 150.0;  // Leave 150px gap between pipes
    
    // Reset passed flag when generating new pipes
    passed = false;
}

// Check if pipe is off screen
bool Pipe::is_off_screen() const {
    return x_position < -50.0;  // Pipe is considered off screen when it moves past left edge
}

// Get passed status
bool Pipe::get_passed() const {
    return passed;
}

// Set passed status
void Pipe::set_passed(bool value) {
    passed = value;
}

// Get x position
double Pipe::get_x_position() const {
    return x_position;
}

// Get top height
double Pipe::get_top_height() const {
    return top_height;
}

// Get bottom height
double Pipe::get_bottom_height() const {
    return bottom_height;
}