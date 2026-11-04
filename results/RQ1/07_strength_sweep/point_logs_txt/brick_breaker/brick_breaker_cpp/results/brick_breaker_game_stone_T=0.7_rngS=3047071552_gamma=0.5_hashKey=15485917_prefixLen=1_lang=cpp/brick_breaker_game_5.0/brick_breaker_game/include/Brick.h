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
 * @brief Represents a brick in the Pong game.
 * 
 * This class manages the brick's position, size, and state (active/inactive).
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object with default position and size.
   */
  Brick();

  /**
   * @brief Destroy the brick.
   * 
   * Marks the brick as inactive, making it disappear from the game.
   * 
   * @return std::string Status message of the destruction operation.
   */
  std::string destroy();

  /**
   * @brief Set the brick's position.
   * 
   * @param x X coordinate of the brick's position.
   * @param y Y coordinate of the brick's position.
   */
  void set_position(int x, int y);

  /**
   * @brief Set the brick's size.
   * 
   * @param width Width of the brick.
   * @param height Height of the brick.
   */
  void set_size(int width, int height);

  /**
   * @brief Get the brick's current x position.
   * 
   * @return int Current x position.
   */
  int get_x() const;

  /**
   * @brief Get the brick's current y position.
   * 
   * @return int Current y position.
   */
  int get_y() const;

  /**
   * @brief Get the brick's width.
   * 
   * @return int Width of the brick.
   */
  int get_width() const;

  /**
   * @brief Get the brick's height.
   * 
   * @return int Height of the brick.
   */
  int get_height() const;

  /**
   * @brief Check if the brick is currently active.
   * 
   * @return true if the brick is active, false otherwise.
   */
  bool is_active() const;

 private:
  int x_;         ///< Current x position of the brick
  int y_;         ///< Current y position of the brick
  int width_;     ///< Width of the brick
  int height_;    ///< Height of the brick
  bool active_;   ///< Whether the brick is currently active (visible and collidable)
};

#endif  // INCLUDE_BRICK_H_