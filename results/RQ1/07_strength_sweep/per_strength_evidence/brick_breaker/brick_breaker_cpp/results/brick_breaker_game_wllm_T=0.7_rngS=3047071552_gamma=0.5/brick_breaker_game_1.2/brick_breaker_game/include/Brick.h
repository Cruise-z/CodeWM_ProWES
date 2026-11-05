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
/// @brief Header file for the Brick class that represents a brick in the Pong game.

#ifndef INCLUDE_BRICK_H_
#define INCLUDE_BRICK_H_

#include <string>

/// @brief The Brick class represents a brick in the Pong game.
class Brick {
 public:
  /// @brief Constructs a new Brick object with default position.
  Brick();

  /// @brief Sets the position of the brick.
  /// @param x The x-coordinate of the brick's position.
  /// @param y The y-coordinate of the brick's position.
  void setPosition(int x, int y);

  /// @brief Gets the x-coordinate of the brick's position.
  /// @return The x-coordinate of the brick's position.
  int getX() const;

  /// @brief Gets the y-coordinate of the brick's position.
  /// @return The y-coordinate of the brick's position.
  int getY() const;

  /// @brief Checks if the brick is destroyed.
  /// @return True if the brick is destroyed, false otherwise.
  bool isDestroyed() const;

  /// @brief Destroys the brick.
  /// @return A string indicating the result of the destroy operation.
  std::string destroy();

 private:
  /// @brief The x-coordinate of the brick's position.
  int x_;

  /// @brief The y-coordinate of the brick's position.
  int y_;

  /// @brief Whether the brick is destroyed.
  bool destroyed_;

  /// @brief The width of the brick.
  static constexpr int kWidth = 80;

  /// @brief The height of the brick.
  static constexpr int kHeight = 30;
};

#endif  // INCLUDE_BRICK_H_