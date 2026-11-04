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

/**
 * @brief Constructs a new Pipe object with default position and dimensions.
 */
Pipe::Pipe()
    : x_(800.0),           // Start off-screen to the right
      y_top_(0.0),          // Top pipe starts at top
      y_bottom_(0.0),       // Bottom pipe starts at bottom
      width_(50.0),         // Default pipe width
      gap_(150.0) {}        // Default gap between pipes

/**
 * @brief Moves the pipe horizontally to simulate scrolling.
 * This decreases the x-coordinate to move the pipe leftward.
 */
void Pipe::move() {
  // Move pipe leftward (decrease x coordinate)
  x_ -= 2.0;  // Adjust this value to control pipe speed
}

/**
 * @brief Generates a new pipe at the right edge of the screen.
 * This resets the pipe's x-coordinate and generates random heights for the pipes.
 */
void Pipe::generate() {
  // Reset x position to the right edge of the screen
  x_ = 800.0;
  
  // Generate random heights for the top and bottom pipes
  // For simplicity, we'll use fixed values in this basic implementation
  // In a full game, these would be randomized
  y_top_ = 0.0;
  y_bottom_ = 300.0;  // This would normally be calculated based on gap_
}