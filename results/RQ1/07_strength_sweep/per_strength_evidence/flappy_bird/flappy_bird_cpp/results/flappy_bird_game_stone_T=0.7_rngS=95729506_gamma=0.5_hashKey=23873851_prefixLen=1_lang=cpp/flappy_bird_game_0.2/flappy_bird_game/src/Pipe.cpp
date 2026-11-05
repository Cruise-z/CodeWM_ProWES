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

// Constructor initializes the pipe at a default position
Pipe::Pipe() 
    : x_position_(kScreenWidth),
      gap_position_(rand() % 200 + 100) {}  // Random gap position between 100 and 300

// Move the pipe horizontally to the left
void Pipe::move() {
  x_position_ -= kPipeSpeed;
}

// Generate a new pipe at the right edge of the screen
void Pipe::generate() {
  x_position_ = kScreenWidth;
  gap_position_ = rand() % 200 + 100;  // Random gap position between 100 and 300
}

// Get the x position of the pipe
double Pipe::get_x_position() const {
  return x_position_;
}

// Get the gap position of the pipe
double Pipe::get_gap_position() const {
  return gap_position_;
}

// Check if the pipe has moved off the screen
bool Pipe::is_off_screen() const {
  return x_position_ + kPipeWidth < 0;
}