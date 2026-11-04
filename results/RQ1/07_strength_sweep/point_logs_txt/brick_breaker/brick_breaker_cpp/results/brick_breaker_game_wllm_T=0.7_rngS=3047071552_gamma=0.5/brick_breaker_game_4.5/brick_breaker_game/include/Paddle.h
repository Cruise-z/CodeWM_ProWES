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

#ifndef INCLUDE_PADDLE_H_
#define INCLUDE_PADDLE_H_

/**
 * @brief Represents the player paddle in the game.
 * 
 * This class encapsulates the paddle's position, movement logic, and 
 * boundary constraints.
 */
class Paddle {
 public:
  /**
   * @brief Constructs a new Paddle object with default position.
   */
  Paddle();

  /**
   * @brief Moves the paddle vertically.
   * 
   * Updates the paddle's position based on its movement speed. This method
   * should be called each frame to animate the paddle's movement.
   * 
   * @param direction Direction of movement: positive for up, negative for down
   */
  void move(float direction);

  /**
   * @brief Gets the current X position of the paddle.
   * 
   * @return float The X coordinate of the paddle's position.
   */
  float getPositionX() const;

  /**
   * @brief Gets the current Y position of the paddle.
   * 
   * @return float The Y coordinate of the paddle's position.
   */
  float getPositionY() const;

  /**
   * @brief Sets the X position of the paddle.
   * 
   * @param x The new X coordinate for the paddle.
   */
  void setPositionX(float x);

  /**
   * @brief Sets the Y position of the paddle.
   * 
   * @param y The new Y coordinate for the paddle.
   */
  void setPositionY(float y);

  /**
   * @brief Gets the width of the paddle.
   * 
   * @return float The width of the paddle.
   */
  float getWidth() const;

  /**
   * @brief Gets the height of the paddle.
   * 
   * @return float The height of the paddle.
   */
  float getHeight() const;

 private:
  /** @brief The X position of the paddle */
  float x_pos_;

  /** @brief The Y position of the paddle */
  float y_pos_;

  /** @brief The width of the paddle */
  float width_;

  /** @brief The height of the paddle */
  float height_;

  /** @brief The speed at which the paddle moves */
  float speed_;
};

#endif  // INCLUDE_PADDLE_H_