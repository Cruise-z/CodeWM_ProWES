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

#include "Food.h"

/**
 * @brief Construct a new Food object
 * 
 * Initializes the food at position (0, 0)
 */
Food::Food()
    : x_(0),
      y_(0),
      active_(false) {
}

/**
 * @brief Destroy the Food object
 */
Food::~Food() = default;

/**
 * @brief Generate food at specified position
 * 
 * @param x the x coordinate to place the food
 * @param y the y coordinate to place the food
 */
void Food::generate(int x, int y) {
    x_ = x;
    y_ = y;
    active_ = true;
}

/**
 * @brief Consume the food (e.g., when snake eats it)
 * 
 * This method marks the food as consumed and resets its position.
 */
void Food::consume() {
    active_ = false;
}

/**
 * @brief Get the current x position of the food
 * 
 * @return int the x coordinate
 */
int Food::getX() const {
    return x_;
}

/**
 * @brief Get the current y position of the food
 * 
 * @return int the y coordinate
 */
int Food::getY() const {
    return y_;
}

/**
 * @brief Check if food is currently active/visible
 * 
 * @return true if food is active
 * @return false if food has been consumed
 */
bool Food::isActive() const {
    return active_;
}