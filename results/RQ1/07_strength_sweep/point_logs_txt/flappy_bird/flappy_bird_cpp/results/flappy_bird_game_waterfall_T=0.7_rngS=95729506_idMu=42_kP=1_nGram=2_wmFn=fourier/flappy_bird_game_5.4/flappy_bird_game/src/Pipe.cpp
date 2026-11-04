#include "Pipe.h"
#include <cstdlib>
#include <ctime>

/**
 * @brief Construct a new Pipe object
 * 
 * Initializes the pipe with default properties and sets up the pipe pair
 */
Pipe::Pipe() : top_pipe_y_(0.0f), 
               bottom_pipe_y_(0.0f), 
               pipe_x_(kPipeX), 
               passed_(false) {
    // Seed the random number generator
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    generate();
}

/**
 * @brief Move the pipes to the left
 * 
 * Updates the position of the pipes based on the game's scroll speed
 */
void Pipe::move() {
    pipe_x_ -= kPipeSpeed;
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
    // Generate a random height for the top pipe (between 50 and 350)
    int pipe_gap_y = std::rand() % 300 + 50;
    
    // Calculate the y positions for top and bottom pipes
    top_pipe_y_ = pipe_gap_y - kPipeGap;
    bottom_pipe_y_ = pipe_gap_y;
    
    // Reset the x position
    pipe_x_ = kPipeX;
    
    // Reset the passed flag
    passed_ = false;
    
    return true;
}

/**
 * @brief Check if the pipe has passed the bird
 * 
 * Determines whether the bird has passed through the pipe pair
 * 
 * @return true if the bird has passed the pipe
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
    pipe_x_ = kPipeX;
    passed_ = false;
}