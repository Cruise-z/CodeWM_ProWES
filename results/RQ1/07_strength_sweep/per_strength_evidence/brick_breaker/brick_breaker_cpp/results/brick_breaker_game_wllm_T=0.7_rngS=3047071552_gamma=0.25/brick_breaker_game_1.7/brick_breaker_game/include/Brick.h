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

#include <string>

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class encapsulates the properties and behavior of a game brick,
 * including its position, status, and destruction logic.
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object with default position and status
   */
  Brick();

  /**
   * @brief Destroy the Brick object
   */
  ~Brick();

  /**
   * @brief Destroy the brick
   * 
   * Marks the brick as destroyed. Once destroyed, the brick should
   * no longer be rendered or participate in collisions.
   * 
   * @return std::string Status message indicating destruction result
   */
  std::string destroy();

  /**
   * @brief Set the brick's position
   * 
   * @param x X coordinate of the brick's position
   * @param y Y coordinate of the brick's position
   */
  void setPosition(int x, int y);

  /**
   * @brief Get the brick's current X position
   * 
   * @return int X coordinate of the brick's position
   */
  int getX() const;

  /**
   * @brief Get the brick's current Y position
   * 
   * @return int Y coordinate of the brick's position
   */
  int getY() const;

  /**
   * @brief Get the brick's width
   * 
   * @return int Width of the brick
   */
  int getWidth() const;

  /**
   * @brief Get the brick's height
   * 
   * @return int Height of the brick
   */
  int getHeight() const;

  /**
   * @brief Check if the brick is destroyed
   * 
   * @return true if the brick is destroyed
   * @return false if the brick is active
   */
  bool isDestroyed() const;

 private:
  // Brick properties
  int x_;           ///< Current X position
  int y_;           ///< Current Y position
  int width_;       ///< Width of the brick
  int height_;      ///< Height of the brick
  bool destroyed_;  ///< Status indicating if the brick is destroyed
};

#endif  // INCLUDE_BRICK_H_