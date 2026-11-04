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
    : x_position_(800.0f),
      y_top_(0.0f),
      y_bottom_(0.0f),
      passed_(false) {
    // Initialize random seed
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    generate();
}

void Pipe::move() {
    x_position_ -= kPipeSpeed;
}

void Pipe::generate() {
    // Generate random height for the gap
    const int kMinGapHeight = 100;
    const int kMaxGapHeight = 300;
    const int kScreenHeight = 600;
    
    // Randomly determine where the gap should be
    int gap_y = kMinGapHeight + std::rand() % (kMaxGapHeight - kMinGapHeight);
    
    // Set pipe positions
    y_top_ = gap_y - kPipeGap;
    y_bottom_ = gap_y + kPipeGap;
    
    // Reset passed flag when generating new pipe
    passed_ = false;
}