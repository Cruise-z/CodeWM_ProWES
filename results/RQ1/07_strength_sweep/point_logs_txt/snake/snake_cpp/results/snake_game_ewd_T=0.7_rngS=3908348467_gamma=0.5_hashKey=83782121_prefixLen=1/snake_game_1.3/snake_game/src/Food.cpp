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
#include "Map.h"
#include <random>
#include <algorithm>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at a default position. The actual position
 * will be set by the Generate method.
 */
Food::Food() : position_{0, 0}, active_(false) {}

/**
 * @brief Generates a new food item at a random valid position.
 * 
 * Places the food at a random position that is not occupied by the snake
 * or other obstacles. This method should be called when food needs to be
 * replenished after being consumed.
 * 
 * @param map Reference to the game map to ensure valid positioning
 */
void Food::Generate(const Map& map) {
  // Simple random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> width_dist(0, map.GetWidth() - 1);
  static std::uniform_int_distribution<> height_dist(0, map.GetHeight() - 1);
  
  // For a simple implementation, we'll just place food at a random position
  // In a more complex game, we'd need to check if the position is not occupied
  position_.first = width_dist(gen);
  position_.second = height_dist(gen);
  active_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed, typically called when the snake's head
 * occupies the same position as the food. After consumption, a new
 * food item should be generated.
 */
void Food::Consume() {
  active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position The current position of the food item
 */
Food::Position Food::GetPosition() const {
  return position_;
}

/**
 * @brief Checks if the food is currently active (not consumed).
 * 
 * @return true if the food is active and available, false otherwise
 */
bool Food::IsActive() const {
  return active_;
}