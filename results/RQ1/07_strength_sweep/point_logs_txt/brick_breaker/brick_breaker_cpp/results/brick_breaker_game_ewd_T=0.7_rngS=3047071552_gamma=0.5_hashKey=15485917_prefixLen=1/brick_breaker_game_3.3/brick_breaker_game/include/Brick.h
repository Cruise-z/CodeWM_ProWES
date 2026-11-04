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

#ifndef INCLUDE_BRICK_H_
#define INCLUDE_BRICK_H_

#include <utility>

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class encapsulates the properties and behavior of a brick,
 * including its position, dimensions, and destruction state.
 */
class Brick {
 public:
    /**
     * @brief Constructs a new Brick object with default position and size
     * 
     * Default position is (0, 0), default width is 50, and default height is 20.
     */
    Brick();

    /**
     * @brief Constructs a new Brick object with specified initial position and size
     * 
     * @param x Initial x-coordinate of the brick
     * @param y Initial y-coordinate of the brick
     * @param width Width of the brick
     * @param height Height of the brick
     */
    Brick(float x, float y, float width, float height);

    /**
     * @brief Gets the current position of the brick
     * 
     * @return std::pair<float, float> The current (x, y) position of the brick
     */
    std::pair<float, float> getPosition() const;

    /**
     * @brief Sets the position of the brick
     * 
     * @param x New x-coordinate of the brick
     * @param y New y-coordinate of the brick
     */
    void setPosition(float x, float y);

    /**
     * @brief Gets the dimensions of the brick
     * 
     * @return std::pair<float, float> The current (width, height) dimensions of the brick
     */
    std::pair<float, float> getDimensions() const;

    /**
     * @brief Sets the dimensions of the brick
     * 
     * @param width New width of the brick
     * @param height New height of the brick
     */
    void setDimensions(float width, float height);

    /**
     * @brief Checks if the brick is destroyed
     * 
     * @return bool True if the brick is destroyed, false otherwise
     */
    bool isDestroyed() const;

    /**
     * @brief Destroys the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
     * 
     * @return void
     */
    void destroy();

 private:
    std::pair<float, float> position_;     ///< Current position of the brick (x, y)
    std::pair<float, float> dimensions_;   ///< Current dimensions of the brick (width, height)
    bool destroyed_;                       ///< Flag indicating whether the brick is destroyed
};

#endif  // INCLUDE_BRICK_H_