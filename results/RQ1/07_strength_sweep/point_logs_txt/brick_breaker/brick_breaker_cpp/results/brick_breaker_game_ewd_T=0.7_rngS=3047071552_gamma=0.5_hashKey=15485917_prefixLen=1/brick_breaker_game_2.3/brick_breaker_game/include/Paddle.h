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
 * including its position and movement logic.
 */
class Paddle {
 public:
    /**
     * @brief Construct a new Paddle object with default position
     * 
     * Initializes the paddle at position (0, 0).
     */
    Paddle();

    /**
     * @brief Set the position of the paddle
     * 
     * @param x The x-coordinate of the paddle's position
     * @param y The y-coordinate of the paddle's position
     */
    void setPosition(int x, int y);

    /**
     * @brief Get the current x-coordinate of the paddle's position
     * 
     * @return int The x-coordinate of the paddle's position
     */
    int getX() const;

    /**
     * @brief Get the current y-coordinate of the paddle's position
     * 
     * @return int The y-coordinate of the paddle's position
     */
    int getY() const;

    /**
     * @brief Move the paddle according to input
     * 
     * Updates the paddle's position based on input direction. This method should be
     * called each frame to respond to player input.
     * 
     * @param direction The direction to move the paddle (-1 for left, 1 for right, 0 for no movement)
     * @return std::string Status message indicating the result of the move operation
     */
    std::string move(int direction);

 private:
    int x_;      ///< The x-coordinate of the paddle's position
    int y_;      ///< The y-coordinate of the paddle's position
    static constexpr int kWidth_ = 100;   ///< Width of the paddle
    static constexpr int kHeight_ = 20;   ///< Height of the paddle
};

#endif  // INCLUDE_PADDLE_H_