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
 * @brief Represents a brick in the game
 * 
 * This class manages the brick's position, size, and state (active/inactive).
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object with default properties
   */
  Brick();

  /**
   * @brief Destroy the brick
   * 
   * Marks the brick as inactive, making it disappear from the game.
   * 
   * @return std::string Status message indicating successful destruction
   */
  std::string destroy();

  /**
   * @brief Set the brick's position
   * 
   * @param x X coordinate of the brick's top-left corner
   * @param y Y coordinate of the brick's top-left corner
   */
  void set_position(int x, int y);

  /**
   * @brief Set the brick's size
   * 
   * @param width Width of the brick
   * @param height Height of the brick
   */
  void set_size(int width, int height);

  /**
   * @brief Get the brick's current X position
   * 
   * @return int Current X position of the brick's top-left corner
   */
  int get_x() const;

  /**
   * @brief Get the brick's current Y position
   * 
   * @return int Current Y position of the brick's top-left corner
   */
  int get_y() const;

  /**
   * @brief Get the brick's width
   * 
   * @return int Current width of the brick
   */
  int get_width() const;

  /**
   * @brief Get the brick's height
   * 
   * @return int Current height of the brick
   */
  int get_height() const;

  /**
   * @brief Check if the brick is currently active
   * 
   * @return true if the brick is active and visible
   * @return false if the brick has been destroyed
   */
  bool is_active() const;

 private:
  int x_;         ///< X coordinate of the brick's top-left corner
  int y_;         ///< Y coordinate of the brick's top-left corner
  int width_;     ///< Width of the brick
  int height_;    ///< Height of the brick
  bool active_;   ///< Flag indicating if the brick is active (visible)
};

#endif  // INCLUDE_BRICK_H_