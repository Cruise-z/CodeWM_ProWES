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
  /// @brief Default constructor for Brick.
  Brick();

  /// @brief Default destructor for Brick.
  ~Brick();

  /// @brief Destroys the brick.
  /// @return String indicating the result of the destroy operation.
  std::string destroy();

  /// @brief Sets the position of the brick.
  /// @param x The x-coordinate of the brick's position.
  /// @param y The y-coordinate of the brick's position.
  void setPosition(int x, int y);

  /// @brief Gets the current x-coordinate of the brick.
  /// @return The x-coordinate of the brick.
  int getX() const;

  /// @brief Gets the current y-coordinate of the brick.
  /// @return The y-coordinate of the brick.
  int getY() const;

  /// @brief Gets the width of the brick.
  /// @return The width of the brick.
  int getWidth() const;

  /// @brief Gets the height of the brick.
  /// @return The height of the brick.
  int getHeight() const;

  /// @brief Checks if the brick is destroyed.
  /// @return True if the brick is destroyed, false otherwise.
  bool isDestroyed() const;

 private:
  /// @brief The x-coordinate of the brick's position.
  int x_;

  /// @brief The y-coordinate of the brick's position.
  int y_;

  /// @brief The width of the brick.
  int width_;

  /// @brief The height of the brick.
  int height_;

  /// @brief Flag indicating whether the brick is destroyed.
  bool destroyed_;
};

#endif  // INCLUDE_BRICK_H_