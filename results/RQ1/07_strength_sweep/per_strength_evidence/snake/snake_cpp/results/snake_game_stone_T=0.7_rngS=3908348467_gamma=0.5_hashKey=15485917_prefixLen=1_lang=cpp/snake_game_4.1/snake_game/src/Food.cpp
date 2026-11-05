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
 * Initializes the food at a default position.
 */
Food::Food() : position_{0, 0}, consumed_(true) {}

/**
 * @brief Generates a new food item at a random position.
 * 
 * This method places the food at a new location, typically after
 * being consumed by the snake or at the start of a new game.
 */
void Food::Generate() {
  // In a real implementation, this would use a proper random number generator
  // For simplicity, we'll use a fixed position here
  // In a complete implementation, this would generate a random position
  // within the map bounds that doesn't collide with the snake
  position_ = {5, 5};  // Placeholder for random generation
  consumed_ = false;
}

/**
 * @brief Consumes the food item.
 * 
 * This method is called when the snake successfully eats the food.
 * It marks the food as consumed and prepares it for regeneration.
 */
void Food::Consume() {
  consumed_ = true;
}

/**
 * @brief Checks if the food is currently consumed.
 * 
 * @return true if the food has been consumed, false otherwise.
 */
bool Food::IsConsumed() const {
  return consumed_;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The position of the food as a coordinate pair.
 */
Food::Position Food::GetPosition() const {
  return position_;
}

/**
 * @brief Sets the position of the food.
 * 
 * @param position The new position for the food.
 */
void Food::SetPosition(const Position& position) {
  position_ = position;
}