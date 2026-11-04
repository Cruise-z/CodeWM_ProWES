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
/// @brief Implementation of the Pipe class that represents pipe entities in the game.

#include "Pipe.h"

/// @brief Constructs a new Pipe object with default state.
Pipe::Pipe() : passed_(false) {}

/// @brief Moves the pipe horizontally.
void Pipe::move() {
  // In a real implementation, this would update the pipe's horizontal position
  // For now, we just ensure the method exists as per the interface
}

/// @brief Generates a new pipe at a random height.
void Pipe::generate() {
  // In a real implementation, this would generate a new pipe with a random height
  // For now, we just ensure the method exists as per the interface
}

/// @brief Checks if the pipe has been passed by the bird.
/// @return True if the pipe has been passed, false otherwise.
bool Pipe::IsPassed() const {
  return passed_;
}

/// @brief Sets the pipe's passed status.
/// @param passed The new passed status.
void Pipe::setPassed(bool passed) {
  passed_ = passed;
}