#include "Pipe.h"
#include <cstdlib>
#include <ctime>

/**
 * @brief Construct a new Pipe object.
 * 
 * Initializes the pipe with default starting position and dimensions.
 */
Pipe::Pipe() : x_position(SCREEN_WIDTH), top_height(0.0f), bottom_height(0.0f), passed(false) {
    generate();
}

/**
 * @brief Destroy the Pipe object.
 */
Pipe::~Pipe() = default;

/**
 * @brief Move the pipe horizontally.
 * 
 * This method updates the pipe's position to simulate movement
 * from right to left across the screen.
 */
void Pipe::move() {
    x_position -= SPEED;
}

/**
 * @brief Generate a new pipe at the right edge of the screen.
 * 
 * This method resets the pipe's position to the far right
 * and randomizes its vertical position to create a new obstacle.
 */
void Pipe::generate() {
    // Seed the random number generator
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
    
    // Generate random heights for the top and bottom pipes
    // Ensure there's enough space for the bird to pass through
    top_height = static_cast<float>(std::rand() % 200 + 50);  // Random height between 50 and 250
    bottom_height = SCREEN_WIDTH - top_height - GAP;  // Calculate bottom pipe height
    
    // Reset x position to the right edge
    x_position = SCREEN_WIDTH;
    
    // Reset passed flag
    passed = false;
}

/**
 * @brief Get the x-coordinate of the pipe's left edge.
 * 
 * @return float The horizontal position of the pipe.
 */
float Pipe::getX() const {
    return x_position;
}

/**
 * @brief Get the height of the top pipe section.
 * 
 * @return float The height of the upper portion of the pipe.
 */
float Pipe::getTopHeight() const {
    return top_height;
}

/**
 * @brief Get the height of the bottom pipe section.
 * 
 * @return float The height of the lower portion of the pipe.
 */
float Pipe::getBottomHeight() const {
    return bottom_height;
}

/**
 * @brief Check if the pipe has moved off the left side of the screen.
 * 
 * @return true If the pipe is no longer visible on screen.
 * @return false If the pipe is still visible on screen.
 */
bool Pipe::isOffScreen() const {
    return x_position + WIDTH < 0.0f;
}

/**
 * @brief Check if the bird has passed the pipe (for scoring).
 * 
 * @return true If the bird has passed this pipe.
 * @return false If the bird hasn't passed this pipe yet.
 */
bool Pipe::hasBeenPassed() const {
    return passed;
}

/**
 * @brief Mark the pipe as passed by the bird.
 */
void Pipe::markAsPassed() {
    passed = true;
}