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

#include <utility>

/**
 * @brief Represents the paddle in the Pong game
 * 
 * This class encapsulates the properties and behavior of the player's paddle,
 * including its position, dimensions, and movement logic.
 */
class Paddle {
 public:
    /**
     * @brief Constructs a new Paddle object with default position and size
     * 
     * Default position is (0, 0), default width is 100, and default height is 20.
     */
    Paddle();

    /**
     * @brief Constructs a new Paddle object with specified initial position and size
     * 
     * @param x Initial x-coordinate of the paddle
     * @param y Initial y-coordinate of the paddle
     * @param width Width of the paddle
     * @param height Height of the paddle
     */
    Paddle(float x, float y, float width, float height);

    /**
     * @brief Gets the current position of the paddle
     * 
     * @return std::pair<float, float> The current (x, y) position of the paddle
     */
    std::pair<float, float> getPosition() const;

    /**
     * @brief Sets the position of the paddle
     * 
     * @param x New x-coordinate of the paddle
     * @param y New y-coordinate of the paddle
     */
    void setPosition(float x, float y);

    /**
     * @brief Gets the dimensions of the paddle
     * 
     * @return std::pair<float, float> The current (width, height) dimensions of the paddle
     */
    std::pair<float, float> getDimensions() const;

    /**
     * @brief Sets the dimensions of the paddle
     * 
     * @param width New width of the paddle
     * @param height New height of the paddle
     */
    void setDimensions(float width, float height);

    /**
     * @brief Moves the paddle left
     * 
     * Adjusts the paddle's x-coordinate to move it leftward.
     * 
     * @return void
     */
    void moveLeft();

    /**
     * @brief Moves the paddle right
     * 
     * Adjusts the paddle's x-coordinate to move it rightward.
     * 
     * @return void
     */
    void moveRight();

 private:
    std::pair<float, float> position_;     ///< Current position of the paddle (x, y)
    std::pair<float, float> dimensions_;   ///< Current dimensions of the paddle (width, height)
    static constexpr float kSpeed_ = 5.0f;  ///< Movement speed of the paddle
};

#endif  // INCLUDE_PADDLE_H_