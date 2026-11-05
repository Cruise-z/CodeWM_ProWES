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
/// @brief Interface for the pipe entity in the Flappy Bird game.

#ifndef INCLUDE_PIPE_H_
#define INCLUDE_PIPE_H_

/// @brief Represents a pipe entity in the Flappy Bird game.
class Pipe {
 public:
  /// @brief Constructs a new Pipe instance.
  Pipe();

  /// @brief Destroys the Pipe instance.
  ~Pipe();

  /// @brief Generates a new pipe at a random position.
  void generate();

  /// @brief Moves the pipe horizontally to simulate scrolling.
  void move();
};

#endif  // INCLUDE_PIPE_H_