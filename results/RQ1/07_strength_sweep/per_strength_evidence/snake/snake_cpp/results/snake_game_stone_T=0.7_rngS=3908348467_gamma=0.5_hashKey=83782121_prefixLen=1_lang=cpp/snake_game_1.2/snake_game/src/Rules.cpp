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
 * Initializes the rules engine with references to game components.
 * 
 * @param snake Reference to the game's snake
 * @param food Reference to the game's food
 * @param map Reference to the game's map
 */
Rules::Rules(const Snake& snake, const Food& food, const Map& map)
    : snake_(snake), food_(food), map_(map) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Determines if the snake's head position is invalid due to collision
 * with its own body or the game boundaries.
 * 
 * @return true if a collision occurred, false otherwise
 */
bool Rules::CheckCollision() const {
  // Get the snake's head position
  Position head_position = snake_.GetPosition();
  
  // Check if head is outside map boundaries
  if (!map_.IsWithinBounds(head_position)) {
    return true;
  }
  
  // Check if head collides with any body segment
  auto body = snake_.GetBody();
  // Skip the first element (head) when checking for self-collision
  auto body_without_head = std::vector<Position>(body.begin() + 1, body.end());
  
  // Check if head position matches any body segment
  return std::find(body_without_head.begin(), body_without_head.end(), head_position) 
         != body_without_head.end();
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines if the snake's head position matches the food position.
 * 
 * @return true if food was consumed, false otherwise
 */
bool Rules::CheckFoodConsumption() const {
  // Check if food is active and snake head position matches food position
  if (!food_.IsActive()) {
    return false;
  }
  
  Position head_position = snake_.GetPosition();
  Position food_position = food_.GetPosition();
  
  return head_position == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method applies the rules to update the game state, such as
 * growing the snake when food is consumed or ending the game on collision.
 */
void Rules::UpdateGameState() {
  // Check for food consumption and handle accordingly
  if (CheckFoodConsumption()) {
    // Consume the food
    food_.Consume();
  }
  
  // Check for collisions - this could end the game
  if (CheckCollision()) {
    // Collision detected - game over logic would be handled elsewhere
    // For now, we just return as the caller should handle game state
    return;
  }
}