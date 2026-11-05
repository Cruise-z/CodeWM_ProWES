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

  /// @brief Moves the pipe horizontally.
  void move();

  /// @brief Generates a new pipe at a random height.
  void generate();

  /// @brief Checks if the pipe has been passed by the bird.
  /// @return True if the pipe has been passed, false otherwise.
  bool IsPassed() const;

  /// @brief Sets the pipe's passed status.
  /// @param passed The new passed status.
  void setPassed(bool passed);

 private:
  /// @brief Indicates whether the pipe has been passed by the bird.
  bool passed_;
};

#endif  // INCLUDE_PIPE_H_