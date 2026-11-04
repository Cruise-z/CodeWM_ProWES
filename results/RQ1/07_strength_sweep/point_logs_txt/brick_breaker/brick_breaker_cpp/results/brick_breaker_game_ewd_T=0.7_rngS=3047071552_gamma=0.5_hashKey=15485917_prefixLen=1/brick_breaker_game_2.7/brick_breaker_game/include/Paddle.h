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
 * The Paddle class manages the position and movement of the player's paddle
 * in the game. It provides methods for updating the paddle's position based on
 * user input and for resetting its position.
 */
class Paddle {
 public:
    /**
     * @brief Constructs a new Paddle object with default position
     * 
     * Initializes the paddle at position (0, 0) with default width and height.
     */
    Paddle();

    /**
     * @brief Moves the paddle according to its current velocity
     * 
     * Updates the paddle's position based on its current velocity. This method
     * should be called each frame to animate the paddle's movement.
     * 
     * @return std::string Status message indicating result of move operation
     */
    std::string move();

    /**
     * @brief Gets the current x-coordinate of the paddle's position
     * 
     * @return float The x-coordinate of the paddle's position
     */
    float getX() const;

    /**
     * @brief Gets the current y-coordinate of the paddle's position
     * 
     * @return float The y-coordinate of the paddle's position
     */
    float getY() const;

    /**
     * @brief Sets the paddle's position to the specified coordinates
     * 
     * @param x The new x-coordinate for the paddle
     * @param y The new y-coordinate for the paddle
     */
    void setPosition(float x, float y);

    /**
     * @brief Gets the current x-component of the paddle's velocity
     * 
     * @return float The x-component of the paddle's velocity
     */
    float getVelocityX() const;

    /**
     * @brief Gets the current y-component of the paddle's velocity
     * 
     * @return float The y-component of the paddle's velocity
     */
    float getVelocityY() const;

    /**
     * @brief Sets the paddle's velocity to the specified components
     * 
     * @param vx The new x-component of the paddle's velocity
     * @param vy The new y-component of the paddle's velocity
     */
    void setVelocity(float vx, float vy);

    /**
     * @brief Gets the width of the paddle
     * 
     * @return float The width of the paddle
     */
    float getWidth() const;

    /**
     * @brief Gets the height of the paddle
     * 
     * @return float The height of the paddle
     */
    float getHeight() const;

 private:
    float x_;         ///< Current x-coordinate of the paddle's position
    float y_;         ///< Current y-coordinate of the paddle's position
    float velocity_x_;///< X-component of the paddle's velocity
    float velocity_y_;///< Y-component of the paddle's velocity
    float width_;     ///< Width of the paddle
    float height_;    ///< Height of the paddle
};

#endif  // INCLUDE_PADDLE_H_