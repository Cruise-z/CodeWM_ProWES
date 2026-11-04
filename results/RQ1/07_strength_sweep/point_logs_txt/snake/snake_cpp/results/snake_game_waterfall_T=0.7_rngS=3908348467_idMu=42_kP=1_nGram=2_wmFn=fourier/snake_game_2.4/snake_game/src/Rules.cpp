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
 * @brief Construct a new Rules object.
 *
 * Initializes the rules with default settings.
 */
Rules::Rules() : is_game_over_(false) {}

/**
 * @brief Check if the snake has collided with itself or the boundaries.
 *
 * @param snake The snake to check for collisions.
 * @param map The map boundaries to check against.
 * @return true if collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  const auto& snake_position = snake.GetPosition();
  auto head = snake_position.front();
  
  // Check boundary collision
  if (head.first < 0 || head.first >= map.GetWidth() || 
      head.second < 0 || head.second >= map.GetHeight()) {
    return true;
  }
  
  // Check self collision (skip the head)
  for (size_t i = 1; i < snake_position.size(); ++i) {
    if (head == snake_position[i]) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Check if the snake has consumed the food.
 *
 * @param snake The snake to check.
 * @param food The food to check against.
 * @return true if food was consumed, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  const auto& snake_position = snake.GetPosition();
  auto head = snake_position.front();
  
  // Get the food position
  auto food_pos = food.GetPosition();
  
  // Check if head position matches food position
  return head == food_pos;
}

/**
 * @brief Update the game state based on current conditions.
 *
 * @param snake The snake whose state may change.
 * @param food The food whose state may change.
 * @param map The map to check boundaries against.
 * @return true if the game should continue, false if game over.
 */
bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    is_game_over_ = true;
    return false;
  }
  
  // Check if food is consumed
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Consume the food
    food->Consume();
    
    // Generate new food
    food->Generate(map.GetWidth() - 1, map.GetHeight() - 1);
  }
  
  return !is_game_over_;
}