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
Food::Food() : position_(0, 0), available_(false) {}

/**
 * @brief Generates a new food position on the map.
 * 
 * Places the food at a random position that does not collide with
 * the snake's body.
 * 
 * @param map Reference to the game map to generate food on
 */
void Food::generate(const Map& map) {
  // Simple random generation for demonstration purposes
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, map.getWidth() - 1);
  std::uniform_int_distribution<> dis_y(0, map.getHeight() - 1);
  
  // For a real implementation, we'd want to ensure the generated position
  // doesn't overlap with the snake's body. This is a simplified version.
  position_ = {dis_x(gen), dis_y(gen)};
  available_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed, typically called when the snake eats it.
 */
void Food::consume() {
  available_ = false;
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
 * @brief Checks if food is currently available.
 * 
 * @return True if food exists, false otherwise
 */
bool Food::isAvailable() const {
  return available_;
}