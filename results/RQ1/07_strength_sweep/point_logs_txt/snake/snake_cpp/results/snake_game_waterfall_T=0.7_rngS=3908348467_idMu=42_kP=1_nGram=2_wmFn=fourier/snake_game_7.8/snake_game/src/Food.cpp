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
 * @brief Construct a new Food object.
 *
 * Initializes the food at a default position.
 */
Food::Food() : is_active_(false) {}

/**
 * @brief Generate a new food item at a random location.
 *
 * Places the food at a new position within the game map boundaries.
 */
void Food::Generate() {
  // In a real implementation, this would generate a random position
  // For now, we'll just activate the food
  is_active_ = true;
}

/**
 * @brief Consume the current food item.
 *
 * Marks the food as consumed, which typically triggers regeneration
 * of a new food item in the next game cycle.
 */
void Food::Consume() {
  is_active_ = false;
}