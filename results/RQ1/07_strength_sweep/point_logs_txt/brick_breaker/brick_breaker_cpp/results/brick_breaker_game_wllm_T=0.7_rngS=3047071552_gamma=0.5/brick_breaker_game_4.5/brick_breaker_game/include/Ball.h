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

#ifndef INCLUDE_BALL_H_
#define INCLUDE_BALL_H_

/**
 * @brief Represents the ball in the game.
 * 
 * This class encapsulates the ball's position, velocity, and movement logic.
 */
class Ball {
 public:
  /**
   * @brief Constructs a new Ball object with default position and velocity.
   */
  Ball();

  /**
   * @brief Moves the ball according to its current velocity.
   * 
   * Updates the ball's position based on its velocity. This method should be
   * called each frame to animate the ball's movement.
   */
  void move();

  /**
   * @brief Gets the current X position of the ball.
   * 
   * @return float The X coordinate of the ball's position.
   */
  float getPositionX() const;

  /**
   * @brief Gets the current Y position of the ball.
   * 
   * @return float The Y coordinate of the ball's position.
   */
  float getPositionY() const;

  /**
   * @brief Gets the current X velocity of the ball.
   * 
   * @return float The X component of the ball's velocity.
   */
  float getVelocityX() const;

  /**
   * @brief Gets the current Y velocity of the ball.
   * 
   * @return float The Y component of the ball's velocity.
   */
  float getVelocityY() const;

  /**
   * @brief Sets the X position of the ball.
   * 
   * @param x The new X coordinate for the ball.
   */
  void setPositionX(float x);

  /**
   * @brief Sets the Y position of the ball.
   * 
   * @param y The new Y coordinate for the ball.
   */
  void setPositionY(float y);

  /**
   * @brief Sets the X velocity of the ball.
   * 
   * @param vx The new X velocity for the ball.
   */
  void setVelocityX(float vx);

  /**
   * @brief Sets the Y velocity of the ball.
   * 
   * @param vy The new Y velocity for the ball.
   */
  void setVelocityY(float vy);

 private:
  /** @brief The X position of the ball */
  float x_pos_;

  /** @brief The Y position of the ball */
  float y_pos_;

  /** @brief The X velocity of the ball */
  float x_vel_;

  /** @brief The Y velocity of the ball */
  float y_vel_;
};

#endif  // INCLUDE_BALL_H_