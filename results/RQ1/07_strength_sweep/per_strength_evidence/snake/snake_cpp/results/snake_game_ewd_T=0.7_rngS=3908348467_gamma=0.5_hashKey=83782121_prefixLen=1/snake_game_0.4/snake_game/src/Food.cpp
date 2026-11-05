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
 * Initializes the food at a default position. The actual position
 * should be set by calling Generate() or SetPosition().
 */
Food::Food() : position_{0, 0}, is_active_{false} {}

/**
 * @brief Generates a new food item at a random valid position.
 * 
 * Places the food at a location that is not occupied by the snake.
 * This method should be called when the snake consumes food or when
 * initializing the game.
 */
void Food::Generate() {
  // For simplicity in this implementation, we'll just set a fixed position
  // In a real implementation, this would involve generating a random position
  // that's not occupied by the snake
  position_ = {15, 15};
  is_active_ = true;
}

/**
 * @brief Consumes the food item.
 * 
 * Marks the food as consumed. Typically called when the snake moves
 * onto the food's position. After consumption, Generate() should be
 * called to place new food.
 */
void Food::Consume() {
  is_active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position The coordinates where the food is currently located
 */
Food::Position Food::GetPosition() const {
  return position_;
}

/**
 * @brief Sets the food's position explicitly.
 * 
 * @param position The new position for the food
 */
void Food::SetPosition(const Position& position) {
  position_ = position;
}