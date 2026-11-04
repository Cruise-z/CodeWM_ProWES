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
 * @brief Represents the paddle entity in the game
 * 
 * The Paddle class manages the position and movement of the player-controlled
 * paddle. It provides methods for updating the paddle's position based on user
 * input and for resetting its position.
 */
class Paddle {
 private:
    float x_;      ///< X coordinate of the paddle's position
    float y_;      ///< Y coordinate of the paddle's position
    float width_;  ///< Width of the paddle
    float height_; ///< Height of the paddle
    float speed_;  ///< Speed of the paddle movement

 public:
    /**
     * @brief Constructs a new Paddle object with default properties
     * 
     * Initializes the paddle at position (0, 0) with default dimensions
     * and speed.
     */
    Paddle();

    /**
     * @brief Gets the current X position of the paddle
     * 
     * @return float The X coordinate of the paddle's position
     */
    float getX() const;

    /**
     * @brief Gets the current Y position of the paddle
     * 
     * @return float The Y coordinate of the paddle's position
     */
    float getY() const;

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

    /**
     * @brief Sets the position of the paddle
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Moves the paddle up
     * 
     * Updates the paddle's Y position to move it upwards.
     * 
     * @return std::string Status message indicating successful movement
     */
    std::string moveUp();

    /**
     * @brief Moves the paddle down
     * 
     * Updates the paddle's Y position to move it downwards.
     * 
     * @return std::string Status message indicating successful movement
     */
    std::string moveDown();
};

#endif  // INCLUDE_PADDLE_H_