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

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class manages the brick's position, size, and destruction state.
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object with default properties
   * 
   * Initializes the brick with default position (0, 0), width (50), and height (20)
   * and sets it as not destroyed.
   */
  Brick();

  /**
   * @brief Destroy the brick
   * 
   * Marks the brick as destroyed. Once destroyed, the brick should no longer
   * participate in collision detection or rendering.
   */
  void destroy();

  /**
   * @brief Check if the brick is destroyed
   * 
   * @return true if the brick is destroyed
   * @return false if the brick is intact
   */
  bool is_destroyed() const;

  /**
   * @brief Get the current x position of the brick
   * 
   * @return int The x coordinate of the brick's position
   */
  int get_x() const;

  /**
   * @brief Get the current y position of the brick
   * 
   * @return int The y coordinate of the brick's position
   */
  int get_y() const;

  /**
   * @brief Get the width of the brick
   * 
   * @return int The width of the brick
   */
  int get_width() const;

  /**
   * @brief Get the height of the brick
   * 
   * @return int The height of the brick
   */
  int get_height() const;

  /**
   * @brief Set the brick's position
   * 
   * @param x The new x coordinate
   * @param y The new y coordinate
   */
  void set_position(int x, int y);

  /**
   * @brief Set the brick's size
   * 
   * @param width The new width of the brick
   * @param height The new height of the brick
   */
  void set_size(int width, int height);

 private:
  std::pair<int, int> position_;  ///< Current position (x, y)
  int width_;                     ///< Width of the brick
  int height_;                    ///< Height of the brick
  bool destroyed_;                ///< Whether the brick has been destroyed
};

#endif  // INCLUDE_BRICK_H_