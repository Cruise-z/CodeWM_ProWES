#include "Pipe.h"
#include <random>

/**
 * @brief Construct a new Pipe object with default parameters.
 */
Pipe::Pipe() : x_position(800.0f), height(200.0f), passed(false) {}

/**
 * @brief Move the pipe horizontally to the left.
 * 
 * This method updates the pipe's x-position to simulate movement.
 */
void Pipe::move() {
    x_position -= SPEED;
}

/**
 * @brief Generate a new pipe at a random height.
 * 
 * Creates a new pipe with randomized height and position.
 */
void Pipe::generate() {
    // Generate a random height between minimum and maximum values
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_real_distribution<float> dis(MIN_HEIGHT, MAX_HEIGHT);
    
    height = dis(gen);
    x_position = 800.0f;  // Reset x position to right edge
    passed = false;       // Reset passed flag
}

/**
 * @brief Get the current X position of the pipe.
 * 
 * @return float The X coordinate of the pipe's position.
 */
float Pipe::getX() const {
    return x_position;
}

/**
 * @brief Get the height of the pipe.
 * 
 * @return float The height of the pipe.
 */
float Pipe::getHeight() const {
    return height;
}

/**
 * @brief Check if the pipe has passed the bird's position.
 * 
 * @return true If the pipe has passed the bird's x-position.
 * @return false Otherwise.
 */
bool Pipe::hasPassed() const {
    return passed;
}

/**
 * @brief Mark the pipe as passed.
 * 
 * Sets the internal flag indicating the pipe has been passed.
 */
void Pipe::markAsPassed() {
    passed = true;
}