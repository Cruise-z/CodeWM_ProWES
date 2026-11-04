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
 * The Ball class manages the position, velocity, and movement of the ball
 * in the game. It provides methods for updating the ball's position based on
 * its velocity and for resetting its position.
 */
class Ball {
 public:
    /**
     * @brief Constructs a new Ball object with default position and velocity
     * 
     * Initializes the ball at position (0, 0) with velocity (0, 0).
     */
    Ball();

    /**
     * @brief Moves the ball according to its current velocity
     * 
     * Updates the ball's position based on its current velocity. This method
     * should be called each frame to animate the ball's movement.
     * 
     * @return std::string Status message indicating result of move operation
     */
    std::string move();

    /**
     * @brief Gets the current x-coordinate of the ball's position
     * 
     * @return float The x-coordinate of the ball's position
     */
    float getX() const;

    /**
     * @brief Gets the current y-coordinate of the ball's position
     * 
     * @return float The y-coordinate of the ball's position
     */
    float getY() const;

    /**
     * @brief Sets the ball's position to the specified coordinates
     * 
     * @param x The new x-coordinate for the ball
     * @param y The new y-coordinate for the ball
     */
    void setPosition(float x, float y);

    /**
     * @brief Gets the current x-component of the ball's velocity
     * 
     * @return float The x-component of the ball's velocity
     */
    float getVelocityX() const;

    /**
     * @brief Gets the current y-component of the ball's velocity
     * 
     * @return float The y-component of the ball's velocity
     */
    float getVelocityY() const;

    /**
     * @brief Sets the ball's velocity to the specified components
     * 
     * @param vx The new x-component of the ball's velocity
     * @param vy The new y-component of the ball's velocity
     */
    void setVelocity(float vx, float vy);

 private:
    float x_;         ///< Current x-coordinate of the ball's position
    float y_;         ///< Current y-coordinate of the ball's position
    float velocity_x_;///< X-component of the ball's velocity
    float velocity_y_;///< Y-component of the ball's velocity
};

#endif  // INCLUDE_BALL_H_