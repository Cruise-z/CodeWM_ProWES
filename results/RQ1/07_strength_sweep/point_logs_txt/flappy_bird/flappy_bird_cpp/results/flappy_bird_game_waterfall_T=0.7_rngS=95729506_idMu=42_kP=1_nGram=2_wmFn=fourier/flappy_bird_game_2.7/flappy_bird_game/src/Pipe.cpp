#include "Pipe.h"
#include <cstdlib>
#include <ctime>

/**
 * @brief Construct a new Pipe object with default position and size.
 */
Pipe::Pipe() 
    : x_position_(800.0f),
      y_position_(0.0f),
      width_(kPipeWidth),
      height_(0.0f),
      is_off_screen_(false) {
    // Seed the random number generator
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
    generate();
}

/**
 * @brief Move the pipe to the left.
 * 
 * This method updates the pipe's x-position to simulate movement
 * across the screen.
 */
void Pipe::move() {
    x_position_ -= kPipeSpeed;
    
    // Mark as off-screen if moved completely off the left side
    if (x_position_ + width_ < 0) {
        is_off_screen_ = true;
    }
}

/**
 * @brief Generate a new pipe at the right edge of the screen.
 * 
 * This method resets the pipe's position to the far right,
 * with a random height to create a new obstacle.
 */
void Pipe::generate() {
    // Reset pipe position to the right edge
    x_position_ = 800.0f;
    
    // Generate a random height for the top pipe (between 50 and 400)
    float top_pipe_height = static_cast<float>(std::rand() % 350 + 50);
    
    // Set the height of the pipe (top pipe height)
    height_ = top_pipe_height;
    
    // Set the y position of the top pipe (at the top of the screen)
    y_position_ = 0.0f;
    
    // Reset off-screen flag
    is_off_screen_ = false;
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
 * @brief Get the current Y position of the pipe.
 * 
 * @return float The Y coordinate of the pipe's position.
 */
float Pipe::GetY() const {
    return y_position_;
}

/**
 * @brief Get the width of the pipe.
 * 
 * @return float The width of the pipe.
 */
float Pipe::GetWidth() const {
    return width_;
}

/**
 * @brief Get the height of the pipe.
 * 
 * @return float The height of the pipe.
 */
float Pipe::GetHeight() const {
    return height_;
}

/**
 * @brief Check if the pipe has moved off the left side of the screen.
 * 
 * @return true If the pipe is no longer visible on screen.
 * @return false If the pipe is still visible on screen.
 */
bool Pipe::IsOffScreen() const {
    return is_off_screen_;
}