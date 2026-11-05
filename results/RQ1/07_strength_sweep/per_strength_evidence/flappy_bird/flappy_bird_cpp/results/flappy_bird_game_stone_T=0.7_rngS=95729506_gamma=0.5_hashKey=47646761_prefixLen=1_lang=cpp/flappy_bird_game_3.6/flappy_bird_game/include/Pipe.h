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
  // Constructor initializes pipe properties
  Pipe();

  // Move the pipe to the left
  void move();

  // Generate a new pipe at the right edge
  void generate();

  // Get the current X position of the pipe
  float GetX() const;

  // Get the current Y position of the pipe
  float GetY() const;

 private:
  float x_position_;
  float y_position_;
  static constexpr float kSpeed = 3.0f;
  static constexpr float kGapSize = 150.0f;
  static constexpr float kPipeWidth = 60.0f;
};

#endif  // INCLUDE_PIPE_H_