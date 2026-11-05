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

  // Move the pipe to the left
  void move();

  // Generate a new pipe at a given position
  void generate(float x, float top_height);

  // Get the current X position of the pipe
  float GetX() const;

  // Get the top height of the pipe
  float GetTopHeight() const;

  // Get the bottom height of the pipe
  float GetBottomHeight() const;

  // Check if the pipe has moved off the screen
  bool IsOffScreen() const;

 private:
  // Current X position of the pipe
  float x_;

  // Height of the top part of the pipe
  float top_height_;

  // Height of the bottom part of the pipe
  float bottom_height_;

  // Flag indicating if the pipe is off screen
  bool off_screen_;
};

#endif  // INCLUDE_PIPE_H_