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
 * @brief Constructs a new Pipe object with default position and dimensions.
 */
Pipe::Pipe() : x_(800.0), y_top_(0.0), y_bottom_(0.0), width_(50.0), gap_(150.0) {
  // Initialize random seed
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
  
  // Generate initial pipe positions
  generate();
}

/**
 * @brief Moves the pipe horizontally to simulate scrolling.
 * 
 * This method decreases the pipe's x-coordinate to create the scrolling effect.
 */
void Pipe::move() {
  // Move pipe leftward (decrease x coordinate)
  x_ -= 2.0;  // Adjust this value to change pipe speed
}

/**
 * @brief Generates a new pipe at a random height.
 * 
 * This method creates a new pipe with random top pipe height,
 * ensuring the gap remains consistent.
 */
void Pipe::generate() {
  // Generate a random height for the top pipe (between 50 and 350)
  int top_height = 50 + std::rand() % 300;
  
  // Set pipe positions
  y_top_ = top_height;
  y_bottom_ = top_height + gap_;
  
  // Reset x position to the right edge of the screen
  x_ = 800.0;
}