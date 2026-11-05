#include "Pipe.h"

/**
 * @brief Construct a new Pipe object at default position.
 */
Pipe::Pipe() : x_position_(kPipeSpawnX), top_height_(0.0f), bottom_y_(0.0f), passed_(false) {
    generate();
}

/**
 * @brief Move the pipe to the left.
 * 
 * This method updates the pipe's x-position to simulate movement.
 */
void Pipe::move() {
    x_position_ -= kPipeSpeed;
}

/**
 * @brief Generate a new pipe at a random height.
 * 
 * This method creates a new pipe with a randomized vertical position
 * while maintaining appropriate spacing from other pipes.
 */
void Pipe::generate() {
    // Generate a random height for the top pipe (between 50 and 400)
    top_height_ = static_cast<float>(rand() % 350 + 50);
    bottom_y_ = top_height_ + kPipeGap;
    passed_ = false;
}

/**
 * @brief Get the current X position of the pipe.
 * 
 * @return float The X coordinate of the pipe's position.
 */
float Pipe::GetX() const {
    return x_position_;
}

/**
 * @brief Get the current Y position of the top pipe.
 * 
 * @return float The Y coordinate of the top pipe's position.
 */
float Pipe::GetTopY() const {
    return top_height_;
}

/**
 * @brief Get the current Y position of the bottom pipe.
 * 
 * @return float The Y coordinate of the bottom pipe's position.
 */
float Pipe::GetBottomY() const {
    return bottom_y_;
}

/**
 * @brief Check if the pipe has moved off-screen.
 * 
 * @return true If the pipe is no longer visible on screen
 * @return false If the pipe is still visible on screen
 */
bool Pipe::IsOffScreen() const {
    return x_position_ + kPipeWidth < 0.0f;
}

/**
 * @brief Check if the bird has passed the pipe.
 * 
 * @param bird_x The X position of the bird
 * @return true If the bird has passed the pipe
 * @return false If the bird hasn't passed the pipe yet
 */
bool Pipe::HasPassed(float bird_x) const {
    return !passed_ && bird_x > x_position_ + kPipeWidth;
}