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
     * @brief Construct a new Paddle object
     * 
     * Initializes the paddle with default position (0, 0) and size (100, 20).
     */
    Paddle();

    /**
     * @brief Destroy the Paddle object
     * 
     * Cleans up any resources held by the paddle.
     */
    ~Paddle() = default;

    /**
     * @brief Move the paddle left
     * 
     * Updates the paddle's position to move it leftward within game boundaries.
     * This method should be called each frame when the player presses the left key.
     * 
     * @return std::string Status message indicating the result of the move operation
     */
    std::string moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's position to move it rightward within game boundaries.
     * This method should be called each frame when the player presses the right key.
     * 
     * @return std::string Status message indicating the result of the move operation
     */
    std::string moveRight();

    /**
     * @brief Get the current x position of the paddle
     * 
     * @return float The x coordinate of the paddle's position
     */
    float getX() const;

    /**
     * @brief Get the current y position of the paddle
     * 
     * @return float The y coordinate of the paddle's position
     */
    float getY() const;

    /**
     * @brief Set the position of the paddle
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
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
    float x_;         ///< Current x position of the paddle
    float y_;         ///< Current y position of the paddle
    float width_;     ///< Width of the paddle
    float height_;    ///< Height of the paddle
};

#endif  // INCLUDE_PADDLE_H_