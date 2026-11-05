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

#ifndef INCLUDE_BRICK_H_
#define INCLUDE_BRICK_H_

#include <utility>

/// @brief Brick class represents a breakable brick in the game
class Brick {
 public:
  /// @brief Default constructor initializes brick at position (0, 0) and sets it as active
  Brick();

  /// @brief Set the position of the brick
  /// @param x X coordinate
  /// @param y Y coordinate
  void setPosition(int x, int y);

  /// @brief Get the current position of the brick
  /// @return std::pair<int, int> representing (x, y) coordinates
  std::pair<int, int> getPosition() const;

  /// @brief Mark the brick as destroyed
  void destroy();

  /// @brief Check if the brick is destroyed
  /// @return true if the brick is destroyed, false otherwise
  bool isDestroyed() const;

 private:
  /// @brief Current position of the brick
  std::pair<int, int> position_;

  /// @brief Flag indicating if the brick is destroyed
  bool is_destroyed_;
};

#endif  // INCLUDE_BRICK_H_