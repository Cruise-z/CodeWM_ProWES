/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include "Pipe.h"
#include <cstdlib>
#include <ctime>

/**
 * @brief Construct a new Pipe object.
 * 
 * Initializes the pipe with default starting position and dimensions.
 */
Pipe::Pipe() : x_position(800.0f), top_height(0.0f), bottom_y(0.0f), 
               bottom_height(0.0f), passed(false) {
    // Seed random number generator
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
}

/**
 * @brief Destroy the Pipe object.
 */
Pipe::~Pipe() = default;

/**
 * @brief Move the pipe horizontally.
 * 
 * This method updates the pipe's position to simulate movement
 * from right to left across the screen.
 */
void Pipe::move() {
    x_position -= SPEED;
}

/**
 * @brief Generate a new pipe at the specified position.
 * 
 * Creates a new pipe with randomized height (within game constraints)
 * at the given x-coordinate.
 * 
 * @param x_position The x-coordinate where the pipe should be generated
 */
void Pipe::generate(float x_position) {
    this->x_position = x_position;
    
    // Generate random height for top pipe (between MIN_HEIGHT and MAX_HEIGHT)
    top_height = static_cast<float>(std::rand() % 
        static_cast<int>(MAX_HEIGHT - MIN_HEIGHT + 1) + MIN_HEIGHT);
    
    // Calculate bottom pipe parameters
    bottom_y = top_height + GAP;
    bottom_height = 600.0f - bottom_y; // Assuming screen height is 600
    
    // Reset passed flag
    passed = false;
}

/**
 * @brief Get the current X position of the pipe.
 * 
 * @return float The pipe's current horizontal position.
 */
float Pipe::getX() const {
    return x_position;
}

/**
 * @brief Get the current Y position of the top pipe.
 * 
 * @return float The top pipe's current vertical position.
 */
float Pipe::getTopY() const {
    return 0.0f; // Top pipe starts at y=0
}

/**
 * @brief Get the height of the top pipe.
 * 
 * @return float The top pipe's height.
 */
float Pipe::getTopHeight() const {
    return top_height;
}

/**
 * @brief Get the Y position of the bottom pipe.
 * 
 * @return float The bottom pipe's current vertical position.
 */
float Pipe::getBottomY() const {
    return bottom_y;
}

/**
 * @brief Get the height of the bottom pipe.
 * 
 * @return float The bottom pipe's height.
 */
float Pipe::getBottomHeight() const {
    return bottom_height;
}

/**
 * @brief Check if the pipe has passed the left edge of the screen.
 * 
 * @return true If the pipe is off-screen to the left
 * @return false If the pipe is still visible on screen
 */
bool Pipe::isOffScreen() const {
    return x_position + WIDTH < 0.0f;
}

/**
 * @brief Check if the bird has passed the pipe (for scoring).
 * 
 * @param bird_x The bird's current X position
 * @return true If the bird has passed the pipe
 * @return false If the bird hasn't passed the pipe yet
 */
bool Pipe::hasBirdPassed(float bird_x) const {
    // Bird is considered to have passed the pipe if it moves past the pipe's x-position
    // and the pipe hasn't been marked as already passed
    if (!passed && bird_x > x_position + WIDTH / 2.0f) {
        passed = true;
        return true;
    }
    return false;
}