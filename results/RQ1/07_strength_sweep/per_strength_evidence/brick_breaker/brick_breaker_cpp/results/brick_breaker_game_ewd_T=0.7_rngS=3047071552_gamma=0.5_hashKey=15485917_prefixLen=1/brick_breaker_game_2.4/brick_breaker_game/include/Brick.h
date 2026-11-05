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
     * @brief Construct a new Brick object with default position and active state
     * 
     * Initializes the brick at position (0, 0) and marks it as active (not destroyed).
     */
    Brick();

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should no longer
     * participate in collision detection or scoring.
     * 
     * @return std::string Status message indicating the result of the destroy operation
     */
    std::string destroy();

    /**
     * @brief Check if the brick is currently active
     * 
     * @return bool True if the brick is active (not destroyed), false otherwise
     */
    bool isActive() const;

    /**
     * @brief Get the current x-coordinate of the brick
     * 
     * @return float The x-coordinate of the brick's position
     */
    float getX() const;

    /**
     * @brief Get the current y-coordinate of the brick
     * 
     * @return float The y-coordinate of the brick's position
     */
    float getY() const;

    /**
     * @brief Set the position of the brick
     * 
     * @param x The new x-coordinate for the brick
     * @param y The new y-coordinate for the brick
     */
    void setPosition(float x, float y);

 private:
    float x_;      ///< Current x-coordinate of the brick
    float y_;      ///< Current y-coordinate of the brick
    bool active_;  ///< Whether the brick is currently active (not destroyed)
};

#endif  // INCLUDE_BRICK_H_