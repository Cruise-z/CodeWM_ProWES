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

/// @file include/Brick.h
/// @brief Interface for the Brick entity class.

#ifndef INCLUDE_BRICK_H_
#define INCLUDE_BRICK_H_

#include <string>

/// @brief Brick class represents the game brick entity.
class Brick {
 public:
  /// @brief Constructs a new Brick object with default position and state.
  Brick();

  /// @brief Destroys the Brick object.
  ~Brick();

  /// @brief Marks the brick as destroyed.
  void destroy();

  /// @brief Checks if the brick is destroyed.
  /// @return True if the brick is destroyed, false otherwise.
  bool isDestroyed() const;

  /// @brief Sets the position of the brick.
  /// @param x X coordinate of the brick.
  /// @param y Y coordinate of the brick.
  void setPosition(int x, int y);

  /// @brief Gets the current X position of the brick.
  /// @return X coordinate of the brick.
  int getX() const;

  /// @brief Gets the current Y position of the brick.
  /// @return Y coordinate of the brick.
  int getY() const;

  /// @brief Gets the width of the brick.
  /// @return Width of the brick.
  int getWidth() const;

  /// @brief Gets the height of the brick.
  /// @return Height of the brick.
  int getHeight() const;

 private:
  // Brick properties
  int x_;          ///< Current X position of the brick.
  int y_;          ///< Current Y position of the brick.
  static constexpr int kDefaultWidth = 80;   ///< Default width of the brick.
  static constexpr int kDefaultHeight = 30;  ///< Default height of the brick.
  bool destroyed_; ///< Flag indicating if the brick is destroyed.
};

#endif  // INCLUDE_BRICK_H_