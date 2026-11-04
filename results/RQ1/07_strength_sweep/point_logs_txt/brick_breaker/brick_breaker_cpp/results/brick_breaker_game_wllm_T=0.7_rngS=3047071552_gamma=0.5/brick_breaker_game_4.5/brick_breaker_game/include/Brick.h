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

/**
 * @brief Represents a brick in the game.
 * 
 * This class encapsulates the brick's position, size, and destruction state.
 */
class Brick {
 public:
  /**
   * @brief Constructs a new Brick object with default position and size.
   */
  Brick();

  /**
   * @brief Destroys the brick.
   * 
   * Marks the brick as destroyed. After calling this method, 
   * isDestroyed() will return true.
   */
  void destroy();

  /**
   * @brief Checks if the brick has been destroyed.
   * 
   * @return bool True if the brick is destroyed, false otherwise.
   */
  bool isDestroyed() const;

  /**
   * @brief Gets the current X position of the brick.
   * 
   * @return float The X coordinate of the brick's position.
   */
  float getPositionX() const;

  /**
   * @brief Gets the current Y position of the brick.
   * 
   * @return float The Y coordinate of the brick's position.
   */
  float getPositionY() const;

  /**
   * @brief Gets the width of the brick.
   * 
   * @return float The width of the brick.
   */
  float getWidth() const;

  /**
   * @brief Gets the height of the brick.
   * 
   * @return float The height of the brick.
   */
  float getHeight() const;

  /**
   * @brief Sets the X position of the brick.
   * 
   * @param x The new X coordinate for the brick.
   */
  void setPositionX(float x);

  /**
   * @brief Sets the Y position of the brick.
   * 
   * @param y The new Y coordinate for the brick.
   */
  void setPositionY(float y);

 private:
  /** @brief The X position of the brick */
  float x_pos_;

  /** @brief The Y position of the brick */
  float y_pos_;

  /** @brief The width of the brick */
  float width_;

  /** @brief The height of the brick */
  float height_;

  /** @brief Whether the brick is destroyed */
  bool destroyed_;
};

#endif  // INCLUDE_BRICK_H_