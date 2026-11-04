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

/// @brief Pipe entity class representing obstacles in the game
class Pipe {
 public:
  /// @brief Constructor initializes pipe at given position
  /// @param x Initial X coordinate
  /// @param y Initial Y coordinate
  Pipe(float x = 0.0f, float y = 0.0f);

  /// @brief Moves the pipe horizontally to the left
  void move();

  /// @brief Generates a new pipe at the specified position
  /// @param x X coordinate for new pipe
  /// @param y Y coordinate for new pipe
  void generate(float x, float y);

  /// @brief Gets the current X position of the pipe
  /// @return Current X coordinate
  float GetX() const;

  /// @brief Gets the current Y position of the pipe
  /// @return Current Y coordinate
  float GetY() const;

 private:
  /// @brief Current X position of the pipe
  float x_position_;

  /// @brief Current Y position of the pipe
  float y_position_;

  /// @brief Horizontal velocity of the pipe
  float velocity_;
};

#endif  // INCLUDE_PIPE_H_