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
 * @brief Construct a new Food object.
 * 
 * Initializes the food with a default invalid position.
 */
Food::Food()
    : x_(-1),
      y_(-1) {}

/**
 * @brief Generate food at a specified position.
 * 
 * Places the food at the given coordinates. The position should be
 * valid according to the game map boundaries.
 * 
 * @param x The x-coordinate where food should be generated.
 * @param y The y-coordinate where food should be generated.
 */
void Food::generate(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Consume the current food.
 * 
 * Marks the current food as consumed. After calling this method,
 * the food position becomes invalid until generate() is called again.
 */
void Food::consume() {
    x_ = -1;
    y_ = -1;
}

/**
 * @brief Get the food's current x-position.
 * 
 * @return int The x-coordinate of the food, or -1 if food is not active.
 */
int Food::getX() const {
    return x_;
}

/**
 * @brief Get the food's current y-position.
 * 
 * @return int The y-coordinate of the food, or -1 if food is not active.
 */
int Food::getY() const {
    return y_;
}

/**
 * @brief Check if food is currently active (has a valid position).
 * 
 * @return true if food is active and has a valid position.
 * @return false if food has been consumed or not yet generated.
 */
bool Food::isActive() const {
    return (x_ != -1) && (y_ != -1);
}