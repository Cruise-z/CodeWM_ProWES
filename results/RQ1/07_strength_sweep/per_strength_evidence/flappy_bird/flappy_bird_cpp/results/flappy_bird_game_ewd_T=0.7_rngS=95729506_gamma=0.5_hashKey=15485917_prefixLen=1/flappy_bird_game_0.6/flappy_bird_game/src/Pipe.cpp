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
 * This method decreases the x-coordinate of the pipe to create the illusion
 * of the bird moving forward through the environment.
 */
void Pipe::move() {
    // Move pipe leftward (decrease x coordinate)
    x_ -= 2.0;  // Adjust this value to control pipe speed
}

/**
 * @brief Generates a new pipe at a random height.
 * 
 * This method creates a new pipe with a random vertical position for the top
 * pipe and calculates the corresponding bottom pipe position to maintain
 * the gap between them.
 */
void Pipe::generate() {
    // Generate a random height for the top pipe
    // The range is from 50 to 400 to ensure the pipe fits within the screen
    // and leaves enough space for the bird to pass through
    int random_height = 50 + std::rand() % 350;
    
    // Set the top pipe's height and y position
    y_top_ = random_height;
    
    // Calculate the bottom pipe's y position and height
    // The bottom pipe starts at the end of the top pipe plus the gap
    y_bottom_ = y_top_ + gap_;
}