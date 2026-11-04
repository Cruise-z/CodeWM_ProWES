#include "Pipe.h"
#include <cstdlib>
#include <ctime>

/**
 * @brief Construct a new Pipe object
 * 
 * Initializes the pipe with default starting position and properties.
 */
Pipe::Pipe() : x_position(800.0f), top_height(0.0f), bottom_y(0.0f), passed(false) {
    // Seed the random number generator
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
    generate();
}

/**
 * @brief Move the pipe horizontally
 * 
 * Updates the pipe's x position to simulate movement across the screen.
 */
void Pipe::move() {
    x_position -= SPEED;
}

/**
 * @brief Generate a new pipe at a random height
 * 
 * Creates a new pipe with a randomized vertical position while maintaining
 * consistent horizontal spacing.
 */
void Pipe::generate() {
    // Reset pipe to right side of screen
    x_position = 800.0f;
    
    // Generate random height for top pipe (between 50 and 350)
    top_height = static_cast<float>(std::rand() % 300 + 50);
    
    // Calculate bottom pipe position and height
    bottom_y = top_height + GAP;
    
    // Reset passed status
    passed = false;
}

/**
 * @brief Check if the pipe has been passed by the bird
 * 
 * @return true If the bird has passed this pipe
 * @return false If the bird has not yet passed this pipe
 */
bool Pipe::getPassed() const {
    return passed;
}

/**
 * @brief Set the pipe's passed status
 * 
 * @param passed The new passed status
 */
void Pipe::setPassed(bool passed) {
    this->passed = passed;
}

/**
 * @brief Get the current X position of the pipe
 * 
 * @return float The horizontal position of the pipe
 */
float Pipe::getX() const {
    return x_position;
}

/**
 * @brief Get the current Y position of the top pipe
 * 
 * @return float The vertical position of the top pipe
 */
float Pipe::getTopY() const {
    return 0.0f;
}

/**
 * @brief Get the height of the top pipe
 * 
 * @return float The height of the top pipe
 */
float Pipe::getTopHeight() const {
    return top_height;
}

/**
 * @brief Get the height of the bottom pipe
 * 
 * @return float The height of the bottom pipe
 */
float Pipe::getBottomHeight() const {
    return 600.0f - bottom_y;
}

/**
 * @brief Check if the pipe is off-screen
 * 
 * @return true If the pipe is no longer visible on screen
 * @return false If the pipe is still visible on screen
 */
bool Pipe::isOffScreen() const {
    return x_position < OFFSCREEN_X;
}