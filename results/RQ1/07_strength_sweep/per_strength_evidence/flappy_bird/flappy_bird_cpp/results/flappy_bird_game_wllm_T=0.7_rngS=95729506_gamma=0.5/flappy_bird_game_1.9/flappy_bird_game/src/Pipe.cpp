#include "Pipe.h"
#include <cstdlib>
#include <ctime>

/**
 * @brief Construct a new Pipe object
 */
Pipe::Pipe()
    : x_position_(800.0f),  // Start off-screen to the right
      top_height_(0.0f),
      bottom_height_(0.0f),
      passed_(false) {
    // Initialize random seed
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
    
    // Generate initial pipe heights
    generate();
}

/**
 * @brief Move the pipe horizontally
 * 
 * This method updates the pipe's position to simulate movement
 * from right to left across the screen.
 */
void Pipe::move() {
    // Move pipe to the left at a constant speed
    x_position_ -= 3.0f;  // Adjust this value to change pipe speed
}

/**
 * @brief Generate a new pipe at a random height
 * 
 * This method creates a new pipe pair with a random gap position.
 */
void Pipe::generate() {
    // Generate a random gap position between 150 and 400 pixels from the top
    const float min_gap = 150.0f;
    const float max_gap = 400.0f;
    const float gap_position = min_gap + static_cast<float>(std::rand()) / 
                              (static_cast<float>(RAND_MAX/(max_gap - min_gap)));
    
    // Set pipe heights
    top_height_ = gap_position;
    bottom_height_ = 600.0f - gap_position;  // Assuming screen height is 600 pixels
    
    // Reset passed flag
    passed_ = false;
    
    // Reset x position to start from the right
    x_position_ = 800.0f;
}

/**
 * @brief Get the pipe's current x position
 * 
 * @return float The pipe's x coordinate
 */
float Pipe::getXPosition() const {
    return x_position_;
}

/**
 * @brief Get the pipe's top height
 * 
 * @return float The height of the top pipe
 */
float Pipe::getTopHeight() const {
    return top_height_;
}

/**
 * @brief Get the pipe's bottom height
 * 
 * @return float The height of the bottom pipe
 */
float Pipe::getBottomHeight() const {
    return bottom_height_;
}

/**
 * @brief Check if the pipe has moved off the screen
 * 
 * @return true If the pipe is no longer visible
 * @return false If the pipe is still visible
 */
bool Pipe::isOffScreen() const {
    // Assuming screen width is 800 pixels, pipe is off screen when it moves past x = -50
    return x_position_ < -50.0f;
}

/**
 * @brief Check if the bird has passed the pipe
 * 
 * @return true If the bird has passed the pipe
 * @return false If the bird hasn't passed the pipe yet
 */
bool Pipe::hasPassed() const {
    return passed_;
}

/**
 * @brief Mark the pipe as having been passed
 */
void Pipe::markAsPassed() {
    passed_ = true;
}