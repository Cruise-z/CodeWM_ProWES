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
 * @brief Brick entity class representing a breakable brick in the game
 * 
 * This class encapsulates the properties and behavior of a brick in the game.
 * It handles the brick's position, state (destroyed or intact), and destruction logic.
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object with default position and intact state
   * 
   * @param x Initial x coordinate
   * @param y Initial y coordinate
   */
  Brick(float x = 0.0f, float y = 0.0f);

  /**
   * @brief Destroy the Brick object
   */
  ~Brick();

  /**
   * @brief Check if the brick is destroyed
   * 
   * @return true If the brick has been destroyed
   * @return false If the brick is still intact
   */
  bool is_destroyed() const;

  /**
   * @brief Destroy the brick
   * 
   * This method marks the brick as destroyed. Once destroyed, the brick
   * cannot be destroyed again.
   * 
   * @return std::string Status message indicating destruction result
   */
  std::string destroy();

  /**
   * @brief Get the current x position of the brick
   * 
   * @return float Current x coordinate
   */
  float get_x() const;

  /**
   * @brief Get the current y position of the brick
   * 
   * @return float Current y coordinate
   */
  float get_y() const;

  /**
   * @brief Get the width of the brick
   * 
   * @return float Brick width
   */
  float get_width() const;

  /**
   * @brief Get the height of the brick
   * 
   * @return float Brick height
   */
  float get_height() const;

 private:
  // Brick properties
  float x_;           ///< Current x position
  float y_;           ///< Current y position
  float width_;       ///< Brick width
  float height_;      ///< Brick height
  bool destroyed_;    ///< Destruction state flag
};

#endif  // INCLUDE_BRICK_H_