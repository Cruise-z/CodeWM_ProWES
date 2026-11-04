#include "Pipe.h"
#include <random>

/**
 * @brief Construct a new Pipe object with default parameters
 */
Pipe::Pipe() : x_position(SCREEN_WIDTH), top_height(0.0), bottom_y(0.0), 
               bottom_height(0.0), passed(false) {
    // Initialize pipe with default parameters
    generate();
}

/**
 * @brief Move the pipe horizontally towards the left
 * 
 * Updates the pipe's X position based on its movement speed.
 * This method should be called every frame.
 */
void Pipe::move() {
    x_position -= PIPE_SPEED;
}

/**
 * @brief Generate a new pipe at the right edge of the screen
 * 
 * Resets the pipe's position to the right side of the screen
 * and sets random height for the gap.
 */
void Pipe::generate() {
    // Reset pipe position to the right edge
    x_position = SCREEN_WIDTH;
    
    // Generate random height for the top pipe (between min and max)
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_real_distribution<double> dis(MIN_PIPE_HEIGHT, MAX_PIPE_HEIGHT);
    
    top_height = dis(gen);
    
    // Calculate bottom pipe properties
    bottom_y = top_height + PIPE_GAP;
    bottom_height = SCREEN_HEIGHT - bottom_y;
    
    // Reset passed flag
    passed = false;
}

/**
 * @brief Get the current X position of the pipe
 * 
 * @return double The pipe's X coordinate
 */
double Pipe::GetX() const {
    return x_position;
}

/**
 * @brief Get the current Y position of the top pipe
 * 
 * @return double The top pipe's Y coordinate
 */
double Pipe::GetTopY() const {
    return 0.0; // Top pipe starts at the top of the screen
}

/**
 * @brief Get the height of the top pipe
 * 
 * @return double The top pipe's height
 */
double Pipe::GetTopHeight() const {
    return top_height;
}

/**
 * @brief Get the Y position of the bottom pipe
 * 
 * @return double The bottom pipe's Y coordinate
 */
double Pipe::GetBottomY() const {
    return bottom_y;
}

/**
 * @brief Get the height of the bottom pipe
 * 
 * @return double The bottom pipe's height
 */
double Pipe::GetBottomHeight() const {
    return bottom_height;
}

/**
 * @brief Check if the pipe has moved off the left side of the screen
 * 
 * @return true If the pipe is off-screen to the left
 * @return false If the pipe is still visible on screen
 */
bool Pipe::IsOffScreen() const {
    return x_position + PIPE_WIDTH < 0.0;
}

/**
 * @brief Check if the bird has passed the pipe
 * 
 * @param bird_y The bird's Y position
 * @return true If the bird has passed the pipe
 * @return false If the bird hasn't passed the pipe yet
 */
bool Pipe::HasPassed(double bird_y) const {
    // If the bird has passed the pipe and we haven't already counted it
    if (!passed && x_position + PIPE_WIDTH < 0.0) {
        passed = true;
        return true;
    }
    return false;
}