#include "Pipe.h"

/**
 * @brief Construct a new Pipe object
 */
Pipe::Pipe()
    : x_position(SCREEN_WIDTH),  // Start off-screen to the right
      gap_position(200.0f),      // Default gap position
      passed(false) {           // Not yet passed
}

/**
 * @brief Move the pipe horizontally
 * 
 * This method updates the pipe's position to simulate movement
 * from right to left across the screen.
 */
void Pipe::move() {
    x_position -= SPEED;
}

/**
 * @brief Generate a new pipe at a random height
 * 
 * This method creates a new pipe pair with a random gap position.
 */
void Pipe::generate() {
    // In a real implementation, this would generate a random gap position
    // For now, we'll keep the default gap position
    x_position = SCREEN_WIDTH;
    passed = false;
}

/**
 * @brief Get the pipe's current x position
 * 
 * @return float The pipe's x coordinate
 */
float Pipe::getX() const {
    return x_position;
}

/**
 * @brief Get the pipe's gap position
 * 
 * @return float The y coordinate of the gap between pipes
 */
float Pipe::getGapPosition() const {
    return gap_position;
}

/**
 * @brief Check if the pipe has moved off-screen
 * 
 * @return true If the pipe is no longer visible
 * @return false If the pipe is still visible
 */
bool Pipe::isOffScreen() const {
    return x_position + PIPE_WIDTH < 0.0f;
}

/**
 * @brief Check if the bird has passed the pipe
 * 
 * @return true If the bird has passed the pipe
 * @return false If the bird hasn't passed the pipe yet
 */
bool Pipe::hasPassed() const {
    return passed;
}

/**
 * @brief Mark the pipe as having been passed
 * 
 * This method sets the passed flag to true after the bird successfully passes.
 */
void Pipe::markAsPassed() {
    passed = true;
}