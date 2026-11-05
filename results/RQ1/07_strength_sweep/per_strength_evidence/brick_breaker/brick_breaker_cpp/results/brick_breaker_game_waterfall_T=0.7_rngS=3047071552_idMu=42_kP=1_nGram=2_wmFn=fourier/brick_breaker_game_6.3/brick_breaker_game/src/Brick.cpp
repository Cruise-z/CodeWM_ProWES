/*
 * Copyright 2023 Your Name
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include "Brick.h"

/*
 * @brief Construct a new Brick object with default position and size.
 */
Brick::Brick()
    : x_(0.0f),
      y_(0.0f),
      width_(50.0f),
      height_(20.0f),
      destroyed_(false) {}

/*
 * @brief Construct a new Brick object with specified position and size.
 *
 * @param x The x coordinate of the brick's top-left corner.
 * @param y The y coordinate of the brick's top-left corner.
 * @param width The width of the brick.
 * @param height The height of the brick.
 */
Brick::Brick(float x, float y, float width, float height)
    : x_(x),
      y_(y),
      width_(width),
      height_(height),
      destroyed_(false) {}

/*
 * @brief Destroy the Brick object
 */
Brick::~Brick() = default;

/*
 * @brief Get the current x position of the brick.
 *
 * @return float The x coordinate of the brick.
 */
float Brick::getX() const {
    return x_;
}

/*
 * @brief Get the current y position of the brick.
 *
 * @return float The y coordinate of the brick.
 */
float Brick::getY() const {
    return y_;
}

/*
 * @brief Set the position of the brick.
 *
 * @param x The new x coordinate.
 * @param y The new y coordinate.
 */
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/*
 * @brief Get the width of the brick.
 *
 * @return float The width of the brick.
 */
float Brick::getWidth() const {
    return width_;
}

/*
 * @brief Get the height of the brick.
 *
 * @return float The height of the brick.
 */
float Brick::getHeight() const {
    return height_;
}

/*
 * @brief Check if the brick is destroyed.
 *
 * @return true If the brick has been destroyed.
 * @return false If the brick is still active.
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/*
 * @brief Destroy the brick.
 *
 * Marks the brick as destroyed. After calling this method,
 * isDestroyed() will return true.
 */
void Brick::destroy() {
    destroyed_ = true;
}