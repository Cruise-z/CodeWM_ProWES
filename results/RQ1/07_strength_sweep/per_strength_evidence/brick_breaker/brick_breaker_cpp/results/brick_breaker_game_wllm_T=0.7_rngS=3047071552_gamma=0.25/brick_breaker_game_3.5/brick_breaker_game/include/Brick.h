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
 * This class encapsulates the brick's position, size, and state.
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object with default position and size.
   */
  Brick();

  /**
   * @brief Destroy the Brick object.
   */
  ~Brick();

  /**
   * @brief Check if the brick is destroyed.
   * 
   * @return true If the brick is destroyed
   * @return false If the brick is active
   */
  bool is_destroyed() const;

  /**
   * @brief Destroy the brick.
   * 
   * @return std::string Status message of the destruction
   */
  std::string destroy();

  /**
   * @brief Get the current x position of the brick.
   * 
   * @return float The x coordinate of the brick
   */
  float get_x() const;

  /**
   * @brief Get the current y position of the brick.
   * 
   * @return float The y coordinate of the brick
   */
  float get_y() const;

  /**
   * @brief Set the x position of the brick.
   * 
   * @param x The new x coordinate
   */
  void set_x(float x);

  /**
   * @brief Set the y position of the brick.
   * 
   * @param y The new y coordinate
   */
  void set_y(float y);

  /**
   * @brief Get the width of the brick.
   * 
   * @return float The width of the brick
   */
  float get_width() const;

  /**
   * @brief Get the height of the brick.
   * 
   * @return float The height of the brick
   */
  float get_height() const;

 private:
  // Brick properties
  float x_;      ///< Current x position
  float y_;      ///< Current y position
  float width_;  ///< Width of the brick
  float height_; ///< Height of the brick
  bool destroyed_; ///< State of the brick (true if destroyed)
};

#endif  // INCLUDE_BRICK_H_