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
     * @brief Construct a new Ball object
     * 
     * Initializes the ball with default position (0, 0) and velocity (0, 0).
     */
    Ball();

    /**
     * @brief Destroy the Ball object
     * 
     * Cleans up any resources held by the ball.
     */
    ~Ball() = default;

    /**
     * @brief Move the ball according to its current velocity
     * 
     * Updates the ball's position based on its velocity. This method
     * should be called each frame to animate the ball's movement.
     * 
     * @return std::string Status message indicating the result of the move operation
     */
    std::string move();

    /**
     * @brief Get the current x position of the ball
     * 
     * @return float The x coordinate of the ball's position
     */
    float getX() const;

    /**
     * @brief Get the current y position of the ball
     * 
     * @return float The y coordinate of the ball's position
     */
    float getY() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the current x velocity of the ball
     * 
     * @return float The x component of the ball's velocity
     */
    float getVelocityX() const;

    /**
     * @brief Get the current y velocity of the ball
     * 
     * @return float The y component of the ball's velocity
     */
    float getVelocityY() const;

    /**
     * @brief Set the velocity of the ball
     * 
     * @param vx The new x velocity
     * @param vy The new y velocity
     */
    void setVelocity(float vx, float vy);

 private:
    float x_;         ///< Current x position of the ball
    float y_;         ///< Current y position of the ball
    float velocity_x_;///< X component of the ball's velocity
    float velocity_y_;///< Y component of the ball's velocity
};

#endif  // INCLUDE_BALL_H_