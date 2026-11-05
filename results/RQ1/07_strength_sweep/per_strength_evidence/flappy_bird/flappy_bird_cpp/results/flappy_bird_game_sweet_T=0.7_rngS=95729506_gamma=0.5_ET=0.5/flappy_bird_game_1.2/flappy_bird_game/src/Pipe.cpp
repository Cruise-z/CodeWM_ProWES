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

/// @file Pipe.cpp
/// @brief Implementation of the pipe entity in the Flappy Bird game.

#include "Pipe.h"

/// @brief Constructs a new Pipe instance.
Pipe::Pipe() = default;

/// @brief Destroys the Pipe instance.
Pipe::~Pipe() = default;

/// @brief Generates a new pipe at a random position.
void Pipe::generate() {
  // In a real implementation, this would set the pipe to a random vertical position
  // For now, we'll just indicate the action occurred
}

/// @brief Moves the pipe horizontally to simulate scrolling.
void Pipe::move() {
  // In a real implementation, this would update the pipe's horizontal position
  // For now, we'll just indicate the action occurred
}