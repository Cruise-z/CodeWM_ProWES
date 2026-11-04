#include "Pipe.h"
#include <cstdlib>
#include <ctime>

/**
 * @brief Construct a new Pipe object
 * 
 * Initializes the pipe with default starting position and properties
 */
Pipe::Pipe() : x_position(SCREEN_WIDTH), top_height(0.0f), bottom_height(0.0f), passed(false) {
    generate();
}

/**
 * @brief Move the pipe horizontally to the left
 * 
 * Updates the pipe's x position by moving it closer to the bird
 */
void Pipe::move() {
    x_position -= SPEED;
}

/**
 * @brief Generate a new pipe at the right edge of the screen
 * 
 * Resets the pipe's position to the far right and sets random height
 */
void Pipe::generate() {
    // Seed the random number generator
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
    
    // Generate random heights for the pipes
    // Top pipe height between 50 and 400
    top_height = static_cast<float>(std::rand() % 350 + 50);
    // Bottom pipe starts after the gap
    bottom_height = SCREEN_WIDTH - top_height - GAP;
    
    // Reset x position to the right edge
    x_position = SCREEN_WIDTH;
    
    // Reset passed flag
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
 * @brief Set the passed status of the pipe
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
    return 0.0f; // Top pipe starts at the top of the screen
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
    return bottom_height;
}

/**
 * @brief Check if the pipe is off-screen (moved completely past the left side)
 * 
 * @return true If the pipe is no longer visible on screen
 * @return false If the pipe is still visible on screen
 */
bool Pipe::isOffScreen() const {
    return x_position + WIDTH < 0.0f;
}