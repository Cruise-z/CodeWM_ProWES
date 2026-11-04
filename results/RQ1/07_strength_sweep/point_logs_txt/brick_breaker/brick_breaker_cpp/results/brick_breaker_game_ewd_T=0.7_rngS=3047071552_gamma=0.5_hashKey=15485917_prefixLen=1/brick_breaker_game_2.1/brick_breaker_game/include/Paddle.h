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
     * @brief Constructs a new Paddle object with default position
     * 
     * Initializes the paddle at the bottom center of the screen.
     */
    Paddle();

    /**
     * @brief Moves the paddle left
     * 
     * Updates the paddle's position to move it leftward.
     * This method should be called when the player presses the left arrow key.
     * 
     * @return std::string Status message indicating the result of the move operation
     */
    std::string moveLeft();

    /**
     * @brief Moves the paddle right
     * 
     * Updates the paddle's position to move it rightward.
     * This method should be called when the player presses the right arrow key.
     * 
     * @return std::string Status message indicating the result of the move operation
     */
    std::string moveRight();

    /**
     * @brief Sets the position of the paddle
     * 
     * @param x X coordinate of the paddle's new position
     * @param y Y coordinate of the paddle's new position
     */
    void setPosition(int x, int y);

    /**
     * @brief Gets the current X position of the paddle
     * 
     * @return int The X coordinate of the paddle's position
     */
    int getX() const;

    /**
     * @brief Gets the current Y position of the paddle
     * 
     * @return int The Y coordinate of the paddle's position
     */
    int getY() const;

    /**
     * @brief Gets the width of the paddle
     * 
     * @return int The width of the paddle in pixels
     */
    int getWidth() const;

    /**
     * @brief Gets the height of the paddle
     * 
     * @return int The height of the paddle in pixels
     */
    int getHeight() const;

 private:
    int x_;      ///< Current X position of the paddle
    int y_;      ///< Current Y position of the paddle
    int width_;  ///< Width of the paddle in pixels
    int height_; ///< Height of the paddle in pixels
};

#endif  // INCLUDE_PADDLE_H_