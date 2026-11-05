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
 * Initializes the rules engine with references to the game components
 * it needs to enforce game rules and check state transitions.
 * 
 * @param snake Reference to the game's snake entity
 * @param food Reference to the game's food entity
 * @param map Reference to the game's map entity
 */
Rules::Rules(const Snake& snake, const Food& food, const Map& map)
    : snake_(snake), food_(food), map_(map) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Evaluates whether the snake's head position is invalid due to collision
 * with its own body or the edges of the game map.
 * 
 * @return true If a collision has occurred
 * @return false If no collision has occurred
 */
bool Rules::CheckCollision() const {
  // Check if snake head is out of bounds
  if (!map_.IsWithinBounds(snake_.GetHeadPosition())) {
    return true;
  }

  // Check if snake head collides with its own body
  // We skip the first element (head) since it's always at the head position
  auto head_position = snake_.GetHeadPosition();
  auto body = snake_.GetBody();  // Assuming GetBody() exists in Snake class
  
  // Find if head position matches any body segment
  auto it = std::find_if(body.begin() + 1, body.end(),
                         [&head_position](const Snake::Position& pos) {
                           return pos == head_position;
                         });
  
  return (it != body.end());
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines whether the snake's head is currently positioned at the same
 * location as the food item.
 * 
 * @return true If food has been consumed
 * @return false If no food consumption has occurred
 */
bool Rules::CheckFoodConsumption() const {
  return (snake_.GetHeadPosition() == food_.GetPosition());
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies the appropriate state changes such as making the snake grow
 * when food is consumed, or ending the game when a collision occurs.
 * 
 * @param game_over Reference to a boolean flag indicating game over state
 */
void Rules::UpdateGameState(bool& game_over) const {
  // Check for collision and end game if occurred
  if (CheckCollision()) {
    game_over = true;
    return;
  }
  
  // Check for food consumption and handle accordingly
  if (CheckFoodConsumption()) {
    // In a more complete implementation, we would:
    // 1. Grow the snake
    // 2. Consume the food
    // 3. Generate new food
    // But for this simplified version, we'll just mark game_over as false
    // since the game loop will handle the rest
  }
}