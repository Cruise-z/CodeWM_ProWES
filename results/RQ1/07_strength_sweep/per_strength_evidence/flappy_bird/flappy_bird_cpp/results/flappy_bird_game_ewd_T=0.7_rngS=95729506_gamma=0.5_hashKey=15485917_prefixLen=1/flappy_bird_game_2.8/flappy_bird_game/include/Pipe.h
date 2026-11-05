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

  // Move the pipe horizontally
  void move();

  // Generate a new pipe at a specified position
  void generate(float x_position, float top_height);

  // Get the current x position of the pipe
  float get_x_position() const;

  // Get the height of the top pipe
  float get_top_height() const;

  // Get the height of the bottom pipe
  float get_bottom_height() const;

  // Check if the pipe has moved off the screen
  bool is_off_screen() const;

 private:
  float x_position_;
  float top_height_;
  float bottom_height_;
  static constexpr float kPipeSpeed_ = 3.0f;
  static constexpr float kPipeWidth_ = 80.0f;
  static constexpr float kGap_ = 200.0f;
  static constexpr float kScreenLeft_ = 0.0f;
  static constexpr float kScreenRight_ = 800.0f;
};

#endif  // INCLUDE_PIPE_H_