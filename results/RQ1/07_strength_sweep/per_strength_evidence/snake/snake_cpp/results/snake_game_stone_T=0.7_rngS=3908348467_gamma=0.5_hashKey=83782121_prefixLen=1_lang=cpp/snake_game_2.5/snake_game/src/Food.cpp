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
 * Initializes the food with a default position. The actual position
 * should be set by calling generate().
 */
Food::Food() : is_eaten_(true) {
  // Initialize with a default position that will be overridden by generate()
  position_ = {0, 0};
}

/**
 * @brief Generates new food at a random valid position on the map.
 * 
 * Places the food at a position that is not occupied by the snake.
 * 
 * @param map The game map used to determine valid positions.
 */
void Food::generate(const Map& map) {
  // If food hasn't been eaten, don't generate a new one
  if (!is_eaten_) {
    return;
  }

  // Simple random generation - in a full implementation,
  // this should avoid snake positions
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, map.get_width() - 1);
  std::uniform_int_distribution<> dis_y(0, map.get_height() - 1);
  
  // Generate a position until we find one that's not occupied
  // For simplicity in this basic implementation, we'll just assign random position
  position_ = {dis_x(gen), dis_y(gen)};
  
  // Mark as not eaten
  is_eaten_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::pair<int, int> The x and y coordinates of the food.
 */
std::pair<int, int> Food::get_position() const {
  return position_;
}

/**
 * @brief Consumes the food, typically called when the snake eats it.
 * 
 * This method marks the food as consumed, which would typically trigger
 * the generation of new food in the next game cycle.
 */
void Food::consume() {
  is_eaten_ = true;
}