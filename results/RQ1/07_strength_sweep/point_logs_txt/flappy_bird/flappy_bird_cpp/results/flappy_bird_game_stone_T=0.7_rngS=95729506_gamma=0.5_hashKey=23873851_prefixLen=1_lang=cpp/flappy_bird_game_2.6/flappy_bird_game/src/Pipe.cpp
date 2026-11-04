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
    : position_x_(800.0),
      top_pipe_height_(0.0),
      bottom_pipe_height_(0.0),
      width_(80.0),
      gap_(200.0),
      speed_(3.0) {
    // Initialize random seed
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    // Generate initial pipe
    generate();
}

void Pipe::move() {
    // Move pipe leftward
    position_x_ -= speed_;
}

void Pipe::generate() {
    // Generate random height for top pipe (between 50 and 400)
    top_pipe_height_ = static_cast<double>(std::rand() % 350 + 50);
    
    // Bottom pipe starts at the top pipe's height plus the gap
    bottom_pipe_height_ = top_pipe_height_ + gap_;
}