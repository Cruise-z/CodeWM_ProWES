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
 * This class encapsulates the properties and behaviors of a brick,
 * including its position, dimensions, and destruction state.
 */
class Brick {
 private:
    double x_;         ///< X coordinate of the brick's top-left corner
    double y_;         ///< Y coordinate of the brick's top-left corner
    double width_;     ///< Width of the brick
    double height_;    ///< Height of the brick
    bool destroyed_;   ///< Flag indicating if the brick has been destroyed

 public:
    /**
     * @brief Construct a new Brick object with default parameters
     * 
     * Creates a brick with default position at (0, 0), width of 50 units,
     * height of 20 units, and not destroyed.
     */
    Brick();

    /**
     * @brief Construct a new Brick object with custom parameters
     * 
     * @param x Initial X coordinate of the top-left corner
     * @param y Initial Y coordinate of the top-left corner
     * @param width Brick width
     * @param height Brick height
     */
    Brick(double x, double y, double width = 50.0, double height = 20.0);

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should no longer
     * participate in collision detection or rendering.
     * 
     * @return std::string Status message
     */
    std::string destroy();

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return bool True if the brick is destroyed, false otherwise
     */
    bool isDestroyed() const;

    /**
     * @brief Get the current X position of the brick
     * 
     * @return double X coordinate of the top-left corner
     */
    double getX() const;

    /**
     * @brief Get the current Y position of the brick
     * 
     * @return double Y coordinate of the top-left corner
     */
    double getY() const;

    /**
     * @brief Get the brick's width
     * 
     * @return double Width value
     */
    double getWidth() const;

    /**
     * @brief Get the brick's height
     * 
     * @return double Height value
     */
    double getHeight() const;

    /**
     * @brief Set the brick's position
     * 
     * @param x New X coordinate of the top-left corner
     * @param y New Y coordinate of the top-left corner
     */
    void setPosition(double x, double y);
};

#endif  // INCLUDE_BRICK_H_