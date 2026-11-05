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

#include <string>

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class encapsulates the properties and behaviors of a game brick,
 * including its position and destruction state.
 */
class Brick {
 public:
    /**
     * @brief Construct a new Brick object with default position and state
     * 
     * Initializes the brick at position (0, 0) and marks it as active (not destroyed).
     */
    Brick();

    /**
     * @brief Set the position of the brick
     * 
     * @param x The x-coordinate of the brick's position
     * @param y The y-coordinate of the brick's position
     */
    void setPosition(int x, int y);

    /**
     * @brief Get the current x-coordinate of the brick's position
     * 
     * @return int The x-coordinate of the brick's position
     */
    int getX() const;

    /**
     * @brief Get the current y-coordinate of the brick's position
     * 
     * @return int The y-coordinate of the brick's position
     */
    int getY() const;

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return true If the brick has been destroyed
     * @return false If the brick is still active
     */
    bool isDestroyed() const;

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
     * 
     * @return std::string Status message indicating the result of the destroy operation
     */
    std::string destroy();

 private:
    int x_;           ///< The x-coordinate of the brick's position
    int y_;           ///< The y-coordinate of the brick's position
    bool destroyed_;  ///< Flag indicating whether the brick is destroyed
};

#endif  // INCLUDE_BRICK_H_