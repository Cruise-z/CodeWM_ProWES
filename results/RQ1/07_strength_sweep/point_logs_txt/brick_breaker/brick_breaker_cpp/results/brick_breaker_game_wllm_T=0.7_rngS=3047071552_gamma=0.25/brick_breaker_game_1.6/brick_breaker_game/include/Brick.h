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
 * @brief Brick entity class
 * 
 * This class represents a brick in the game, handling its state,
 * position, and destruction properties.
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object
   * 
   * @param x X coordinate of the brick's top-left corner
   * @param y Y coordinate of the brick's top-left corner
   * @param width Width of the brick
   * @param height Height of the brick
   */
  Brick(int x = 0, int y = 0, int width = 50, int height = 20);

  /**
   * @brief Destroy the Brick object
   */
  ~Brick();

  /**
   * @brief Destroy the brick
   * 
   * This method marks the brick as destroyed and returns a status
   * indicating the destruction result.
   * 
   * @return std::string Status message indicating destruction result
   */
  std::string destroy();

  /**
   * @brief Check if the brick is destroyed
   * 
   * @return true if the brick is destroyed
   * @return false if the brick is active
   */
  bool isDestroyed() const;

  /**
   * @brief Set the brick's position
   * 
   * @param x X coordinate
   * @param y Y coordinate
   */
  void setPosition(int x, int y);

  /**
   * @brief Get the brick's current X position
   * 
   * @return int X coordinate
   */
  int getX() const;

  /**
   * @brief Get the brick's current Y position
   * 
   * @return int Y coordinate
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

 private:
  // Brick properties
  int x_;
  int y_;
  int width_;
  int height_;
  bool destroyed_;
};

#endif  // INCLUDE_BRICK_H_