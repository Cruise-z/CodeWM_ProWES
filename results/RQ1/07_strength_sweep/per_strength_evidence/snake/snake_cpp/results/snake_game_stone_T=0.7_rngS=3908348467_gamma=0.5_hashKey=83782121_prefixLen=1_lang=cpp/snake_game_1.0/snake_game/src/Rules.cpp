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

#include "Rules.h"
#include <algorithm>

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules with references to the game components
 * needed for rule enforcement.
 * 
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @param map Reference to the game map
 */
Rules::Rules(const Snake& snake, const Food& food, const Map& map)
    : snake_(snake), food_(food), map_(map) {}

/**
 * @brief Checks for collisions between the snake and game boundaries or itself.
 * 
 * This method determines if the snake has collided with the game map
 * boundaries or with its own body segments.
 * 
 * @return bool True if a collision occurred, false otherwise
 */
bool Rules::CheckCollision() const {
  // Get the snake's head position
  auto head_position = snake_.GetPosition();
  
  // Check if head is outside the map boundaries
  if (!map_.IsWithinBounds(head_position)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  auto body = snake_.GetBody();
  // Skip the first element (head) when checking for collisions with body
  auto body_segments = std::vector<std::pair<int, int>>(body.begin() + 1, body.end());
  
  // Check if head position matches any body segment
  return std::find(body_segments.begin(), body_segments.end(), head_position) != body_segments.end();
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * This method verifies if the snake's head is at the same position
 * as the food item.
 * 
 * @return bool True if food was consumed, false otherwise
 */
bool Rules::CheckFoodConsumption() const {
  // Get the snake's head position
  auto head_position = snake_.GetPosition();
  
  // Get the food position
  auto food_position = food_.GetPosition();
  
  // Check if they match
  return head_position == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the game state transitions, such as growing
 * the snake when food is consumed or ending the game when a collision occurs.
 */
void Rules::UpdateGameState() {
  // In this simple implementation, we don't need to do anything special
  // since the Game class handles the main logic flow.
  // However, in a more complex game, this could handle things like:
  // - Score updates
  // - Level progression
  // - Difficulty adjustments
  // - Power-up effects
}