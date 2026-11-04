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

Pipe::Pipe() 
    : x_(800.0f),  // Start off-screen to the right
      y_(0.0f),
      width_(50.0f),
      height_(300.0f),
      passed_(false) {
    // Initialize random seed
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
    // Generate initial pipe position
    generate();
}

void Pipe::move() {
    // Move pipe leftward
    x_ -= 2.0f;
}

void Pipe::generate() {
    // Reset passed status
    passed_ = false;
    
    // Generate a random height for the top pipe
    float pipe_gap = 150.0f;  // Gap between top and bottom pipes
    float max_height = 400.0f - pipe_gap - 50.0f;  // Max height for top pipe
    
    // Generate random y position for the top pipe
    y_ = static_cast<float>(std::rand() % static_cast<int>(max_height));
    
    // Bottom pipe starts after the gap
    // This ensures the gap is always centered vertically
}