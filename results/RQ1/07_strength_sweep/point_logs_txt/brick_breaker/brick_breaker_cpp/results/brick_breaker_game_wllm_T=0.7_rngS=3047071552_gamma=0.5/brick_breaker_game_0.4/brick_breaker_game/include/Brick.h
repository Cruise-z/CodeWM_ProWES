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
/// @brief Interface for the Brick domain entity.

#ifndef INCLUDE_BRICK_H_
#define INCLUDE_BRICK_H_

#include <string>

/// @brief Brick class represents the game brick entity and its state.
class Brick {
 public:
  /// @brief Constructs a new Brick object with default position and status.
  Brick();

  /// @brief Destroys the Brick object.
  ~Brick();

  /// @brief Checks if the brick is destroyed.
  /// @return True if the brick is destroyed, false otherwise.
  bool isDestroyed() const;

  /// @brief Destroys the brick.
  void destroy();

  /// @brief Sets the position of the brick.
  /// @param x The x coordinate of the brick's position.
  /// @param y The y coordinate of the brick's position.
  void setPosition(int x, int y);

  /// @brief Gets the current x position of the brick.
  /// @return The x coordinate of the brick's position.
  int getX() const;

  /// @brief Gets the current y position of the brick.
  /// @return The y coordinate of the brick's position.
  int getY() const;

 private:
  // Brick properties
  int x_;           ///< Current x position of the brick
  int y_;           ///< Current y position of the brick
  bool destroyed_;  ///< Flag indicating if the brick is destroyed
};

#endif  // INCLUDE_BRICK_H_