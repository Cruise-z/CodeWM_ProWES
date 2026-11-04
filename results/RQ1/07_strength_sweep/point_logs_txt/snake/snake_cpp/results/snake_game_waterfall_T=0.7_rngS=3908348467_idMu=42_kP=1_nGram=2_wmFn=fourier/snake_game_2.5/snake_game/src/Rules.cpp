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

Rules::Rules() : is_game_over_(false) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head = snake.GetHead();
  
  // Check if head is out of bounds
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if snake collides with itself
  return snake.CheckSelfCollision();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  Position head = snake.GetHead();
  
  // Get the food position
  Position food_pos = food.GetPosition();
  
  // Check if head position matches food position
  return (head.x == food_pos.x && head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Currently, this method doesn't modify any internal state
  // but could be extended to handle game state updates
  // such as scoring, level progression, etc.
  
  // For now, it just checks if the game should end due to collision
  if (CheckCollision(*snake, map)) {
    is_game_over_ = true;
  }
}