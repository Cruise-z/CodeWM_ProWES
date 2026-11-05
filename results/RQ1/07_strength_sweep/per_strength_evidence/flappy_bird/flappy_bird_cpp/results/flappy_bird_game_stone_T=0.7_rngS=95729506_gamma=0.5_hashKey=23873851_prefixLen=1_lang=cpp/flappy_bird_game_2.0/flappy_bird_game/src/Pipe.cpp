#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(double x, double y, double width) 
    : x_(x), y_(y), width_(width), height_(0.0) {}

// Move method implementation
void Pipe::move() {
    // Move the pipe to the left (decrease x position)
    x_ -= 5.0;
}

// GetX method implementation
double Pipe::GetX() const {
    return x_;
}

// GetY method implementation
double Pipe::GetY() const {
    return y_;
}

// GetWidth method implementation
double Pipe::GetWidth() const {
    return width_;
}

// GetHeight method implementation
double Pipe::GetHeight() const {
    return height_;
}

// IsOffScreen method implementation
bool Pipe::IsOffScreen() const {
    // Pipe is off screen if its x position is less than negative width
    return x_ < -width_;
}

// GenerateNextPipe method implementation
void Pipe::GenerateNextPipe(double pipe_gap, double screen_width, double min_pipe_height, double max_pipe_height) {
    // Set x position to the right edge of the screen
    x_ = screen_width;
    
    // Generate random height for the top pipe
    // Note: We'll generate a random height between min_pipe_height and max_pipe_height
    // For simplicity, using a fixed approach here
    height_ = min_pipe_height + (max_pipe_height - min_pipe_height) * 0.5;
    
    // Position the top pipe at the top of the screen
    y_ = 0;
    
    // The bottom pipe will start at the bottom of the top pipe + pipe_gap
    // This is a simplified approach - in a real implementation,
    // you'd want to ensure the gap is properly positioned
}