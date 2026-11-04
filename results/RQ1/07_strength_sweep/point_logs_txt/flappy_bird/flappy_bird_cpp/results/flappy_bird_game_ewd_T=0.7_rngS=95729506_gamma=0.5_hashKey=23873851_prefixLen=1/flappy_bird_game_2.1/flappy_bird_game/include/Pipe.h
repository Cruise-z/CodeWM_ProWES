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

class Pipe {
 public:
  // Default constructor
  Pipe();

  // Move the pipe to the left
  void move();

  // Generate a new pipe at a random height
  void generate();

  // Get the current X position of the pipe
  float GetX() const;

  // Get the current Y position of the pipe
  float GetY() const;

  // Get the width of the pipe
  float GetWidth() const;

  // Get the height of the pipe
  float GetHeight() const;

 private:
  // Current X position of the pipe
  float x_;
  
  // Current Y position of the pipe
  float y_;
  
  // Width of the pipe
  static constexpr float kWidth = 50.0f;
  
  // Height of the pipe
  static constexpr float kHeight = 300.0f;
  
  // Speed at which the pipe moves left
  static constexpr float kSpeed = 2.0f;
};

#endif  // INCLUDE_PIPE_H_