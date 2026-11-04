#include "Pipe.h"
#include <cstdlib>
#include <ctime>

/**
 * @brief Construct a new Pipe object at default position.
 */
Pipe::Pipe() : x_position_(kPipeX), passed_(false) {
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
 * This method resets the pipe's position and sets a new random height
 * for the gap in the pipe.
 */
void Pipe::generate() {
    // Seed the random number generator
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
    
    // Generate a random height for the top pipe (between 50 and 350)
    top_height_ = static_cast<float>(std::rand() % 300 + 50);
    bottom_y_ = top_height_ + kGapSize;
    x_position_ = kPipeX;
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
    return 0.0f;
}

/**
 * @brief Get the height of the top pipe.
 * 
 * @return float The height of the top pipe.
 */
float Pipe::GetTopHeight() const {
    return top_height_;
}

/**
 * @brief Get the Y position of the bottom pipe.
 * 
 * @return float The Y coordinate of the bottom pipe's position.
 */
float Pipe::GetBottomY() const {
    return bottom_y_;
}

/**
 * @brief Get the height of the bottom pipe.
 * 
 * @return float The height of the bottom pipe.
 */
float Pipe::GetBottomHeight() const {
    // Bottom pipe height is determined by screen height minus top pipe height and gap size
    // Assuming standard screen height of 600 pixels for calculation
    return 600.0f - bottom_y_;
}

/**
 * @brief Check if the pipe has passed the bird.
 * 
 * @return true If the pipe has passed the bird's x position.
 * @return false If the pipe hasn't passed the bird's x position.
 */
bool Pipe::HasPassed() const {
    return passed_;
}

/**
 * @brief Mark the pipe as passed.
 * 
 * This method marks the pipe as having been passed by the bird,
 * which is used to track when the bird scores points.
 */
void Pipe::MarkAsPassed() {
    passed_ = true;
}