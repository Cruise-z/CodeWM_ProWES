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
 *        Handles brick position, size, and destruction state.
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object with default position and size.
   */
  Brick();

  /**
   * @brief Destroy the brick.
   * @return std::string indicating destruction result
   */
  std::string destroy();

  /**
   * @brief Set the brick's position.
   * @param x X coordinate
   * @param y Y coordinate
   */
  void set_position(int x, int y);

  /**
   * @brief Set the brick's size.
   * @param width Width of the brick
   * @param height Height of the brick
   */
  void set_size(int width, int height);

  /**
   * @brief Get the brick's X position.
   * @return int X position
   */
  int get_x() const;

  /**
   * @brief Get the brick's Y position.
   * @return int Y position
   */
  int get_y() const;

  /**
   * @brief Get the brick's width.
   * @return int Width
   */
  int get_width() const;

  /**
   * @brief Get the brick's height.
   * @return int Height
   */
  int get_height() const;

  /**
   * @brief Check if the brick is active (not destroyed).
   * @return bool True if active, false otherwise
   */
  bool is_active() const;

 private:
  int x_;         ///< X position of the brick
  int y_;         ///< Y position of the brick
  int width_;     ///< Width of the brick
  int height_;    ///< Height of the brick
  bool active_;   ///< Whether the brick is active (not destroyed)
};

#endif  // INCLUDE_BRICK_H_