#include "Pipe.h"
#include <random>

/**
 * @brief Construct a new Pipe object with default parameters
 */
Pipe::Pipe() 
    : x_position(SCREEN_WIDTH),
      top_height(MIN_PIPE_HEIGHT + static_cast<double>(rand() % static_cast<int>(MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT))),
      bottom_y(top_height + PIPE_GAP),
      bottom_height(SCREEN_HEIGHT - (top_height + PIPE_GAP)),
      passed(false) {}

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
    x_position = SCREEN_WIDTH;
    top_height = MIN_PIPE_HEIGHT + static_cast<double>(rand() % static_cast<int>(MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT)));
    bottom_y = top_height + PIPE_GAP;
    bottom_height = SCREEN_HEIGHT - (top_height + PIPE_GAP);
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
    return 0.0;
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
    if (!passed && x_position + PIPE_WIDTH < 0.0) {
        passed = true;
        return true;
    }
    return false;
}