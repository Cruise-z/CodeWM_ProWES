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

#include <string>

/**
 * @brief Represents the paddle in the Pong game
 * 
 * This class encapsulates the properties and behaviors of the game paddle,
 * including its position, velocity, and movement logic.
 */
class Paddle {
 public:
    /**
     * @brief Construct a new Paddle object with default position and velocity
     * 
     * Initializes the paddle at position (0, 0) with zero velocity.
     */
    Paddle();

    /**
     * @brief Move the paddle according to its current velocity
     * 
     * Updates the paddle's position based on its current velocity.
     * This method should be called each frame to animate the paddle's movement.
     * 
     * @return std::string Status message indicating the result of the move operation
     */
    std::string move();

    /**
     * @brief Get the current x-coordinate of the paddle
     * 
     * @return float The x-coordinate of the paddle's position
     */
    float getX() const;

    /**
     * @brief Get the current y-coordinate of the paddle
     * 
     * @return float The y-coordinate of the paddle's position
     */
    float getY() const;

    /**
     * @brief Set the position of the paddle
     * 
     * @param x The new x-coordinate for the paddle
     * @param y The new y-coordinate for the paddle
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the current velocity in the x-direction
     * 
     * @return float The velocity in the x-direction
     */
    float getVelocityX() const;

    /**
     * @brief Get the current velocity in the y-direction
     * 
     * @return float The velocity in the y-direction
     */
    float getVelocityY() const;

    /**
     * @brief Set the velocity of the paddle
     * 
     * @param vx The new velocity in the x-direction
     * @param vy The new velocity in the y-direction
     */
    void setVelocity(float vx, float vy);

 private:
    float x_;         ///< Current x-coordinate of the paddle
    float y_;         ///< Current y-coordinate of the paddle
    float velocity_x_;///< Velocity in the x-direction
    float velocity_y_;///< Velocity in the y-direction
};

#endif  // INCLUDE_PADDLE_H_