#include "Pipe.h"
#include <cstdlib>
#include <ctime>

/**
 * @brief Construct a new Pipe object
 * 
 * Initializes the pipe with default properties and sets up the pipe pair
 */
Pipe::Pipe() : x_position_(kPipeSpawnX), 
               top_height_(0.0f), 
               bottom_y_(0.0f), 
               bottom_height_(0.0f), 
               passed_(false) {
    // Seed the random number generator
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    generate();
}

/**
 * @brief Move the pipes to the left
 * 
 * Updates the position of the pipes based on the game's scrolling speed
 */
void Pipe::move() {
    x_position_ -= kPipeSpeed;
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
    // Generate a random height for the top pipe (between 50 and 400)
    top_height_ = static_cast<float>(std::rand() % 350 + 50);
    
    // Calculate the bottom pipe properties
    bottom_y_ = top_height_ + kGapSize;
    bottom_height_ = 600.0f - bottom_y_;  // Assuming screen height is 600
    
    // Reset the passed flag
    passed_ = false;
    
    // Successfully generated
    return true;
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
 * @brief Get the top pipe's y position
 * 
 * @return float The vertical position of the top pipe
 */
float Pipe::getTopY() const {
    return 0.0f;  // Top pipe starts at y=0
}

/**
 * @brief Get the top pipe's height
 * 
 * @return float The height of the top pipe
 */
float Pipe::getTopHeight() const {
    return top_height_;
}

/**
 * @brief Get the bottom pipe's y position
 * 
 * @return float The vertical position of the bottom pipe
 */
float Pipe::getBottomY() const {
    return bottom_y_;
}

/**
 * @brief Get the bottom pipe's height
 * 
 * @return float The height of the bottom pipe
 */
float Pipe::getBottomHeight() const {
    return bottom_height_;
}

/**
 * @brief Check if the pipe has passed the bird
 * 
 * Used to determine when to update the score
 * 
 * @return true if the pipe has passed the bird's x position
 * @return false otherwise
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
    x_position_ = kPipeSpawnX;
    passed_ = false;
}