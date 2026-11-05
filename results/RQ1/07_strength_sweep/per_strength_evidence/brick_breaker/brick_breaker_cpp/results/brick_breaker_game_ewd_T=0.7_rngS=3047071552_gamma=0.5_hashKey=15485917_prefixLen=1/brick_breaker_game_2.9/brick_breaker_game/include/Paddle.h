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
 * This class manages the paddle's position, size, and movement logic.
 */
class Paddle {
 public:
    /**
     * @brief Construct a new Paddle object with default position and size
     * 
     * Default position is (0, 0), default width is 100, and default height is 20.
     */
    Paddle();

    /**
     * @brief Construct a new Paddle object with specified position and size
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param width Width of the paddle
     * @param height Height of the paddle
     */
    Paddle(float x, float y, float width, float height);

    /**
     * @brief Move the paddle left
     * 
     * Updates the paddle's x position to move it left.
     * 
     * @return std::string Status message indicating the result of the move operation
     */
    std::string moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's x position to move it right.
     * 
     * @return std::string Status message indicating the result of the move operation
     */
    std::string moveRight();

    /**
     * @brief Get the current x position of the paddle
     * 
     * @return float Current x coordinate
     */
    float getX() const;

    /**
     * @brief Get the current y position of the paddle
     * 
     * @return float Current y coordinate
     */
    float getY() const;

    /**
     * @brief Get the width of the paddle
     * 
     * @return float Width of the paddle
     */
    float getWidth() const;

    /**
     * @brief Get the height of the paddle
     * 
     * @return float Height of the paddle
     */
    float getHeight() const;

    /**
     * @brief Set the position of the paddle
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void setPosition(float x, float y);

 private:
    float x_;      ///< Current x position
    float y_;      ///< Current y position
    float width_;  ///< Width of the paddle
    float height_; ///< Height of the paddle
};

#endif  // INCLUDE_PADDLE_H_