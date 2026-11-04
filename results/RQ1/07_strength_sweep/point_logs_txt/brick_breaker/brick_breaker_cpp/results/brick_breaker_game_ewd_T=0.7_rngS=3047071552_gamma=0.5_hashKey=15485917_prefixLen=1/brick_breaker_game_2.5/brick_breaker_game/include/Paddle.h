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
 * This class encapsulates the properties and behavior of the player's paddle,
 * including its position and movement logic.
 */
class Paddle {
 public:
    /**
     * @brief Construct a new Paddle object with default position
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     */
    ~Paddle();

    /**
     * @brief Move the paddle left or right
     * 
     * This method updates the paddle's position based on the direction.
     * It should be called each frame to respond to user input.
     * 
     * @param direction The direction to move (-1 for left, 1 for right)
     * @return std::string Status message of the move operation
     */
    std::string move(int direction);

    /**
     * @brief Get the current X position of the paddle
     * 
     * @return float The X coordinate of the paddle's position
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the paddle
     * 
     * @return float The Y coordinate of the paddle's position
     */
    float getY() const;

    /**
     * @brief Set the position of the paddle
     * 
     * @param x The new X coordinate
     * @param y The new Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the width of the paddle
     * 
     * @return float The width of the paddle
     */
    float getWidth() const;

    /**
     * @brief Get the height of the paddle
     * 
     * @return float The height of the paddle
     */
    float getHeight() const;

 private:
    float x_;           ///< Current X position of the paddle
    float y_;           ///< Current Y position of the paddle
    float width_;       ///< Width of the paddle
    float height_;      ///< Height of the paddle
};

#endif  // INCLUDE_PADDLE_H_