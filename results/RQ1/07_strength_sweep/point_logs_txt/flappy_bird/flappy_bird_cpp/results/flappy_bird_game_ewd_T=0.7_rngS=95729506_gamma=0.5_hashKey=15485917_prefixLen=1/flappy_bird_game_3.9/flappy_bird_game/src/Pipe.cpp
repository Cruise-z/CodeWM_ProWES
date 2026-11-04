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
 * @brief Constructs a new Pipe object
 * 
 * Initializes the pipe at a default position with random height.
 */
Pipe::Pipe() : x_position_(kPipeXStart), 
               top_pipe_height_(0.0f), 
               bottom_pipe_y_(0.0f),
               passed_bird_(false) {
  generate();
}

/**
 * @brief Moves the pipe leftward
 * 
 * Updates the pipe's x-position to simulate movement across the screen.
 */
void Pipe::move() {
  x_position_ -= kPipeSpeed;
}

/**
 * @brief Generates a new pipe at a random height
 * 
 * Creates a new pipe with a randomized gap position for the bird to navigate through.
 */
void Pipe::generate() {
  // Seed the random number generator
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
  
  // Generate a random height for the top pipe
  top_pipe_height_ = static_cast<float>(std::rand() % 
    static_cast<int>(kPipeHeightMax - kPipeHeightMin) + 
    static_cast<int>(kPipeHeightMin));
  
  // Calculate the bottom pipe's y position
  bottom_pipe_y_ = top_pipe_height_ + kPipeGap;
  
  // Reset the passed bird flag
  passed_bird_ = false;
  
  // Reset x position to start
  x_position_ = kPipeXStart;
}

/**
 * @brief Gets the current x-position of the pipe
 * 
 * @return float The x-coordinate of the pipe's position
 */
float Pipe::get_x_position() const {
  return x_position_;
}

/**
 * @brief Gets the top pipe's bottom y-coordinate
 * 
 * @return float The y-coordinate where the top pipe ends
 */
float Pipe::get_top_pipe_bottom() const {
  return top_pipe_height_;
}

/**
 * @brief Gets the bottom pipe's top y-coordinate
 * 
 * @return float The y-coordinate where the bottom pipe begins
 */
float Pipe::get_bottom_pipe_top() const {
  return bottom_pipe_y_;
}

/**
 * @brief Checks if the pipe has passed the bird's position
 * 
 * @return bool True if the pipe has moved past the bird's x position
 */
bool Pipe::has_passed_bird() const {
  return passed_bird_;
}

/**
 * @brief Checks if the bird collides with this pipe
 * 
 * @param bird_y The bird's current y-position
 * @param bird_radius The bird's radius for collision detection
 * @return bool True if collision occurs with either pipe segment
 */
bool Pipe::check_collision(float bird_y, float bird_radius) const {
  // Check if bird is within the horizontal bounds of the pipe
  if (x_position_ <= bird_radius || x_position_ >= kPipeWidth + bird_radius) {
    return false;
  }

  // Check collision with top pipe
  if (bird_y <= top_pipe_height_) {
    return true;
  }

  // Check collision with bottom pipe
  if (bird_y >= bottom_pipe_y_) {
    return true;
  }

  return false;
}