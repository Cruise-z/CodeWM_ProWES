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

/// @file Pipe.h
/// @brief Header file for the Pipe class that represents pipe entities in the game.

#ifndef INCLUDE_PIPE_H_
#define INCLUDE_PIPE_H_

/// @brief Class representing a pipe entity in the Flappy Bird game.
class Pipe {
 public:
  /// @brief Constructs a new Pipe object with default state.
  Pipe();

  /// @brief Moves the pipe horizontally to simulate scrolling.
  void move();

  /// @brief Generates a new pipe at the specified position.
  /// @param x The x-coordinate where the pipe should be generated.
  void generate(int x);

  /// @brief Checks if the pipe has been passed by the bird.
  /// @return True if the pipe has been passed, false otherwise.
  bool isPassed() const;

  /// @brief Gets the x-coordinate of the pipe.
  /// @return The x-coordinate as an integer.
  int getX() const;

  /// @brief Gets the y-coordinate of the top pipe.
  /// @return The y-coordinate as an integer.
  int getTopY() const;

  /// @brief Gets the height of the top pipe.
  /// @return The height as an integer.
  int getTopHeight() const;

  /// @brief Gets the y-coordinate of the bottom pipe.
  /// @return The y-coordinate as an integer.
  int getBottomY() const;

  /// @brief Gets the height of the bottom pipe.
  /// @return The height as an integer.
  int getBottomHeight() const;

 private:
  /// @brief The x-coordinate of the pipe.
  int x_;

  /// @brief The y-coordinate of the top pipe.
  int top_y_;

  /// @brief The height of the top pipe.
  int top_height_;

  /// @brief The y-coordinate of the bottom pipe.
  int bottom_y_;

  /// @brief The height of the bottom pipe.
  int bottom_height_;

  /// @brief Flag indicating whether the pipe has been passed.
  bool passed_;
};

#endif  // INCLUDE_PIPE_H_