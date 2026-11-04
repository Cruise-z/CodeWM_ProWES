#include "Pipe.h"

/**
 * @brief Construct a new Pipe object
 */
Pipe::Pipe() 
    : x_position_(800.0f),
      top_height_(0.0f),
      bottom_y_(0.0f),
      bottom_height_(0.0f) {
    generate();
}

/**
 * @brief Destroy the Pipe object
 */
Pipe::~Pipe() = default;

/**
 * @brief Move the pipe horizontally
 * 
 * This method updates the pipe's position to simulate movement
 * from right to left across the screen.
 */
void Pipe::move() {
    x_position_ -= kSpeed_;
}

/**
 * @brief Generate a new pipe at a random height
 * 
 * This method creates a new pipe with a random vertical position
 * to create varying obstacles for the player.
 */
void Pipe::generate() {
    // Generate a random height for the top pipe (between 50 and 400)
    top_height_ = 50.0f + static_cast<float>(rand() % 350);
    
    // Calculate bottom pipe properties based on gap and top pipe height
    bottom_y_ = top_height_ + kGap_;
    bottom_height_ = 600.0f - bottom_y_;  // Assuming screen height is 600
    
    // Reset x position to the right side of the screen
    x_position_ = 800.0f;
}