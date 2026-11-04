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

#include <string>

/**
 * @brief Represents the ball in the Pong game
 * 
 * This class encapsulates the properties and behavior of the game ball,
 * including its position, velocity, and movement logic.
 */
class Ball {
 public:
    /**
     * @brief Construct a new Ball object with default position and velocity
     */
    Ball();

    /**
     * @brief Destroy the Ball object
     */
    ~Ball();

    /**
     * @brief Move the ball according to its current velocity
     * 
     * This method updates the ball's position based on its velocity.
     * It should be called each frame to animate the ball's movement.
     * 
     * @return std::string Status message of the move operation
     */
    std::string move();

    /**
     * @brief Get the current X position of the ball
     * 
     * @return float The X coordinate of the ball's position
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the ball
     * 
     * @return float The Y coordinate of the ball's position
     */
    float getY() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x The new X coordinate
     * @param y The new Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the X velocity of the ball
     * 
     * @return float The velocity in the X direction
     */
    float getVelocityX() const;

    /**
     * @brief Get the Y velocity of the ball
     * 
     * @return float The velocity in the Y direction
     */
    float getVelocityY() const;

    /**
     * @brief Set the velocity of the ball
     * 
     * @param vx The new X velocity
     * @param vy The new Y velocity
     */
    void setVelocity(float vx, float vy);

 private:
    float x_;           ///< Current X position of the ball
    float y_;           ///< Current Y position of the ball
    float velocity_x_;  ///< Velocity in the X direction
    float velocity_y_;  ///< Velocity in the Y direction
};

#endif  // INCLUDE_BALL_H_