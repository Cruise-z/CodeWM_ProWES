#include "Pipe.h"
#include <cstdlib>
#include <ctime>

/**
 * @brief Construct a new Pipe object
 * 
 * Initializes the pipe with default properties and sets up the pipe pair
 */
Pipe::Pipe() : x_position_(800.0f), gap_position_(300.0f), passed_(false), visible_(true) {
    // Seed the random number generator
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
}

/**
 * @brief Move the pipes to the left
 * 
 * Updates the position of the pipes based on the game's scroll speed
 */
void Pipe::move() {
    x_position_ -= kPipeSpeed;
    
    // Reset pipe when it moves off screen
    if (x_position_ < kPipeExitX) {
        reset();
    }
}

/**
 * @brief Generate a new pair of pipes
 * 
 * Creates a new pair of top and bottom pipes at a random height
 * 
 * @return true if pipe pair was successfully generated
 * @return false if generation failed
 */
bool Pipe::generate() {
    // Generate a random gap position between 100 and 500
    gap_position_ = 100.0f + static_cast<float>(std::rand() % 400);
    x_position_ = 800.0f; // Reset x position
    passed_ = false;      // Reset passed flag
    visible_ = true;      // Make visible
    
    return true;
}

/**
 * @brief Check if the pipe has passed the bird
 * 
 * Determines whether the bird has passed through the pipe pair
 * 
 * @return true if the pipe has been passed
 * @return false if the pipe hasn't been passed yet
 */
bool Pipe::hasPassed() const {
    return passed_;
}

/**
 * @brief Reset the pipe state
 * 
 * Resets the pipe to its initial state
 */
void Pipe::reset() {
    x_position_ = 800.0f;
    passed_ = false;
    visible_ = true;
}

/**
 * @brief Get the x position of the pipe
 * 
 * @return float The horizontal position of the pipe
 */
float Pipe::getX() const {
    return x_position_;
}

/**
 * @brief Get the gap position of the pipe
 * 
 * @return float The vertical position of the gap between top and bottom pipes
 */
float Pipe::getGapPosition() const {
    return gap_position_;
}

/**
 * @brief Check if the pipe is visible on screen
 * 
 * @return true if the pipe is visible
 * @return false if the pipe is off-screen
 */
bool Pipe::isVisible() const {
    return visible_;
}