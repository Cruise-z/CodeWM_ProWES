#include "Pipe.h"
#include <cstdlib>
#include <ctime>

/**
 * @brief Construct a new Pipe object
 * 
 * Initializes the pipe with default starting position and properties.
 */
Pipe::Pipe() : x_position_(SCREEN_WIDTH), top_height_(0.0f), bottom_y_(0.0f), 
               bottom_height_(0.0f), passed_(false) {
    generate();
}

/**
 * @brief Move the pipe horizontally to the left
 * 
 * Updates the pipe's x position to simulate movement across the screen.
 */
void Pipe::move() {
    x_position_ -= SPEED;
}

/**
 * @brief Generate a new pipe at the right edge of the screen
 * 
 * Resets the pipe's position to the right edge and sets it to an unpassed state.
 */
void Pipe::generate() {
    // Seed the random number generator
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
    
    // Generate random heights for the pipes
    top_height_ = static_cast<float>(std::rand() % 300 + 50);  // Random height between 50 and 350
    bottom_y_ = top_height_ + GAP;
    bottom_height_ = SCREEN_WIDTH - bottom_y_;  // Bottom pipe height
    
    // Reset x position to the right edge
    x_position_ = SCREEN_WIDTH;
    
    // Reset passed flag
    passed_ = false;
}

/**
 * @brief Check if the pipe has been passed by the bird
 * 
 * @return true If the pipe has been passed
 * @return false If the pipe has not been passed
 */
bool Pipe::getPassed() const {
    return passed_;
}

/**
 * @brief Mark the pipe as passed
 * 
 * Sets the pipe's passed flag to true, indicating the bird has successfully flown past it.
 */
void Pipe::setPassed() {
    passed_ = true;
}

/**
 * @brief Get the current X position of the pipe
 * 
 * @return float The horizontal position of the pipe
 */
float Pipe::getX() const {
    return x_position_;
}

/**
 * @brief Get the current Y position of the top pipe
 * 
 * @return float The vertical position of the top pipe
 */
float Pipe::getTopY() const {
    return 0.0f;  // Top pipe starts at the top of the screen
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
 * @brief Get the height of the bottom pipe
 * 
 * @return float The height of the bottom pipe
 */
float Pipe::getBottomHeight() const {
    return bottom_height_;
}

/**
 * @brief Check if the pipe is off-screen (moved completely to the left)
 * 
 * @return true If the pipe is off-screen
 * @return false If the pipe is still visible
 */
bool Pipe::isOffScreen() const {
    return x_position_ + WIDTH < 0.0f;
}