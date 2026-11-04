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

#ifndef INCLUDE_PIPE_H_
#define INCLUDE_PIPE_H_

// Forward declaration to avoid circular dependency
class Pipe;

#include <iostream>

class Pipe {
 public:
  // Default constructor
  Pipe();

  // Destructor
  ~Pipe();

  // Move the pipe horizontally
  void move();

  // Generate a new pipe at a given position
  void generate(float x_position);

  // Get the current X position of the pipe
  float getX() const;

  // Get the current Y position of the pipe
  float getY() const;

  // Check if the pipe has moved off the screen
  bool isOffScreen() const;

 private:
  // Current X position of the pipe
  float x_position_;

  // Current Y position of the pipe
  float y_position_;

  // Width of the pipe
  static constexpr float kWidth = 50.0f;

  // Gap between top and bottom pipes
  static constexpr float kGap = 150.0f;

  // Speed at which the pipe moves
  static constexpr float kSpeed = 2.0f;

  // Whether the pipe has been passed by the bird
  bool passed_;
};

#endif  // INCLUDE_PIPE_H_