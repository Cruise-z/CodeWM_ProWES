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
 * This class manages the brick's position, size, and state (whether it's destroyed or not).
 */
class Brick {
 public:
    /**
     * @brief Construct a new Brick object with default position and size
     * 
     * Default position is (0, 0), default width is 50, and default height is 20.
     * The brick is initially not destroyed.
     */
    Brick();

    /**
     * @brief Construct a new Brick object with specified position and size
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param width Width of the brick
     * @param height Height of the brick
     * The brick is initially not destroyed.
     */
    Brick(float x, float y, float width, float height);

    /**
     * @brief Destroy the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should no longer be rendered or considered in collisions.
     * 
     * @return std::string Status message indicating the result of the destroy operation
     */
    std::string destroy();

    /**
     * @brief Get the current x position of the brick
     * 
     * @return float Current x coordinate
     */
    float getX() const;

    /**
     * @brief Get the current y position of the brick
     * 
     * @return float Current y coordinate
     */
    float getY() const;

    /**
     * @brief Get the width of the brick
     * 
     * @return float Width of the brick
     */
    float getWidth() const;

    /**
     * @brief Get the height of the brick
     * 
     * @return float Height of the brick
     */
    float getHeight() const;

    /**
     * @brief Check if the brick is destroyed
     * 
     * @return bool True if the brick is destroyed, false otherwise
     */
    bool isDestroyed() const;

    /**
     * @brief Set the position of the brick
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void setPosition(float x, float y);

 private:
    float x_;         ///< Current x position
    float y_;         ///< Current y position
    float width_;     ///< Width of the brick
    float height_;    ///< Height of the brick
    bool destroyed_;  ///< Whether the brick has been destroyed
};

#endif  // INCLUDE_BRICK_H_