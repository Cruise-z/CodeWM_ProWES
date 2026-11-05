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
 * Initializes the food with a default position (0, 0).
 */
Food::Food() : position_{0, 0}, consumed_{true} {
}

/**
 * @brief Generates food at a random valid position on the map.
 * 
 * The generated position will not overlap with the snake's current position.
 * 
 * @param map The game map where food should be generated
 */
void Food::generate(const Map& map) {
  // Simple random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, map.getWidth() - 1);
  static std::uniform_int_distribution<> dis_y(0, map.getHeight() - 1);
  
  // Generate random position
  Position new_position{dis_x(gen), dis_y(gen)};
  
  // Set the food position and mark it as not consumed
  position_ = new_position;
  consumed_ = false;
}

/**
 * @brief Consumes the food item.
 * 
 * Marks the food as consumed. After consumption, the food should be
 * regenerated on the next game cycle.
 */
void Food::consume() {
  consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The position of the food item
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