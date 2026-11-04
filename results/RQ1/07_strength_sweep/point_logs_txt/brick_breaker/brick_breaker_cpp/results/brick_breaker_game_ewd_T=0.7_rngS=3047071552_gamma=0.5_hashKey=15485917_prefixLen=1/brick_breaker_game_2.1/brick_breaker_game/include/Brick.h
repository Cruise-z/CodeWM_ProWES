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
 * This class encapsulates the properties and behavior of a brick,
 * including its position and destruction state.
 */
class Brick {
 public:
    /**
     * @brief Constructs a new Brick object with default position and state
     * 
     * Initializes the brick at a default position and marks it as active.
     */
    Brick();

    /**
     * @brief Destroys the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should no longer
     * participate in collision detection or rendering.
     * 
     * @return std::string Status message indicating the result of the destroy operation
     */
    std::string destroy();

    /**
     * @brief Sets the position of the brick
     * 
     * @param x X coordinate of the brick's new position
     * @param y Y coordinate of the brick's new position
     */
    void setPosition(int x, int y);

    /**
     * @brief Gets the current X position of the brick
     * 
     * @return int The X coordinate of the brick's position
     */
    int getX() const;

    /**
     * @brief Gets the current Y position of the brick
     * 
     * @return int The Y coordinate of the brick's position
     */
    int getY() const;

    /**
     * @brief Gets the width of the brick
     * 
     * @return int The width of the brick in pixels
     */
    int getWidth() const;

    /**
     * @brief Gets the height of the brick
     * 
     * @return int The height of the brick in pixels
     */
    int getHeight() const;

    /**
     * @brief Checks if the brick is currently active
     * 
     * @return bool True if the brick is active, false if it has been destroyed
     */
    bool isActive() const;

 private:
    int x_;       ///< Current X position of the brick
    int y_;       ///< Current Y position of the brick
    int width_;   ///< Width of the brick in pixels
    int height_;  ///< Height of the brick in pixels
    bool active_; ///< Whether the brick is currently active
};

#endif  // INCLUDE_BRICK_H_