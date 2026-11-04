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
 * including its position, dimensions, and destruction state.
 */
class Brick {
 public:
    /**
     * @brief Construct a new Brick object with default position and size
     */
    Brick();

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Destroy the brick
     * 
     * This method marks the brick as destroyed. Once destroyed, 
     * the brick should no longer be rendered or considered in collisions.
     * 
     * @return std::string Status message of the destroy operation
     */
    std::string destroy();

    /**
     * @brief Check if the brick is currently destroyed
     * 
     * @return true if the brick is destroyed, false otherwise
     */
    bool isDestroyed() const;

    /**
     * @brief Get the current X position of the brick
     * 
     * @return float The X coordinate of the brick's position
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the brick
     * 
     * @return float The Y coordinate of the brick's position
     */
    float getY() const;

    /**
     * @brief Set the position of the brick
     * 
     * @param x The new X coordinate
     * @param y The new Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Get the width of the brick
     * 
     * @return float The width of the brick
     */
    float getWidth() const;

    /**
     * @brief Get the height of the brick
     * 
     * @return float The height of the brick
     */
    float getHeight() const;

 private:
    float x_;           ///< Current X position of the brick
    float y_;           ///< Current Y position of the brick
    float width_;       ///< Width of the brick
    float height_;      ///< Height of the brick
    bool destroyed_;    ///< Flag indicating if the brick is destroyed
};

#endif  // INCLUDE_BRICK_H_