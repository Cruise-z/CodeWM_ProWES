#include "Pipe.h"
#include <cstdlib>
#include <ctime>

/**
 * @brief Construct a new Pipe object with default parameters
 */
Pipe::Pipe() : x_position_(kPipeXPosition), 
               top_height_(0.0f), 
               bottom_y_(0.0f), 
               bottom_height_(0.0f), 
               is_active_(false) {
    // Seed random number generator
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
    
    // Generate initial pipe heights
    generate();
}

/**
 * @brief Move the pipe to the left
 * 
 * This method updates the pipe's x position, simulating horizontal movement
 * to create the illusion of the bird flying through pipes.
 */
void Pipe::move() {
    x_position_ -= kPipeSpeed;
}

/**
 * @brief Generate a new pipe at the right edge of the screen
 * 
 * This method resets the pipe's position to the far right, allowing it to
 * be reused for a new pipe generation cycle.
 */
void Pipe::generate() {
    // Reset pipe position to the right edge
    x_position_ = kPipeXPosition;
    
    // Generate random height for top pipe (between 50 and 350)
    top_height_ = static_cast<float>(std::rand() % 300 + 50);
    
    // Calculate bottom pipe properties
    bottom_y_ = top_height_ + kGapSize;
    bottom_height_ = 600.0f - bottom_y_;  // Assuming screen height is 600
    
    // Mark pipe as active
    is_active_ = true;
}

/**
 * @brief Get the current X position of the pipe
 * 
 * @return float The X coordinate of the pipe's position
 */
float Pipe::getX() const {
    return x_position_;
}

/**
 * @brief Get the current Y position of the top pipe
 * 
 * @return float The Y coordinate of the top pipe's position
 */
float Pipe::getTopY() const {
    return 0.0f;  // Top pipe starts at y=0
}

/**
 * @brief Get the height of the top pipe
 * 
 * @return float The height of the top pipe
 */
float Pipe::getTopHeight() const {
    return top_height_;
}

/**
 * @brief Get the Y position of the bottom pipe
 * 
 * @return float The Y coordinate of the bottom pipe's position
 */
float Pipe::getBottomY() const {
    return bottom_y_;
}

/**
 * @brief Get the height of the bottom pipe
 * 
 * @return float The height of the bottom pipe
 */
float Pipe::getBottomHeight() const {
    return bottom_height_;
}

/**
 * @brief Check if the pipe has moved off the left side of the screen
 * 
 * @return true If the pipe is no longer visible on the screen
 * @return false If the pipe is still visible on the screen
 */
bool Pipe::isOffScreen() const {
    return x_position_ < -kPipeWidth;
}