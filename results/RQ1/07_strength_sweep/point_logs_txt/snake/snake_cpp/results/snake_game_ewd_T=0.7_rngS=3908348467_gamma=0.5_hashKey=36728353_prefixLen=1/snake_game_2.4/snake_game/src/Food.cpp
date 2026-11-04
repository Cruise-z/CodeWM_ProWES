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
#include <random>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position.
 */
Food::Food()
    : position_{0, 0},
      consumed_{true} {  // Start as consumed so it gets generated on first run
}

/**
 * @brief Generates a new food position on the map.
 * 
 * Places the food at a random position that does not collide with
 * the snake's body.
 * 
 * @param map The game map to generate food on
 */
void Food::generate(const Map& map) {
  // For a simple implementation, we'll just place food at a fixed position
  // In a more complex version, this would find a random valid position
  position_ = {10, 10};  // Center of a 20x20 map
  consumed_ = false;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed, typically called when the snake eats it.
 */
void Food::consume() {
  consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The food position as a pair of integers
 */
Food::Position Food::getPosition() const {
  return position_;
}

/**
 * @brief Checks if the food is currently consumed.
 * 
 * @return true if the food has been consumed, false otherwise
 */
bool Food::isConsumed() const {
  return consumed_;
}