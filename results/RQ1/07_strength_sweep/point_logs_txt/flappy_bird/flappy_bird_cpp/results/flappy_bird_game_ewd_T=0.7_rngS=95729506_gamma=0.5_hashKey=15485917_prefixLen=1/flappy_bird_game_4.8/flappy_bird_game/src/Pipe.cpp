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
 * @brief Constructs a new Pipe object.
 * 
 * Initializes the pipe with default properties including position and size.
 */
Pipe::Pipe() : x_position_(800.0f), y_position_(0.0f) {
  // Seed the random number generator
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
}

/**
 * @brief Moves the pipe horizontally to simulate scrolling.
 * 
 * This method updates the pipe's x-position to create the illusion of
 * the bird moving forward through the pipes.
 */
void Pipe::move() {
  // Move pipe leftward
  x_position_ -= 5.0f;
}

/**
 * @brief Generates a new pipe at a random height.
 * 
 * This method creates a new pipe with randomized vertical positioning
 * to provide varying challenge for the player.
 */
void Pipe::generate() {
  // Generate a random y position for the top pipe
  // The range is from 0 to (screen_height - kPipeGap_ - kPipeHeight_)
  y_position_ = static_cast<float>(std::rand() % 300);  // Assuming screen height of 600
}

/**
 * @brief Gets the current x-position of the pipe.
 * 
 * @return float The x-coordinate of the pipe's position.
 */
float Pipe::get_x_position() const {
  return x_position_;
}