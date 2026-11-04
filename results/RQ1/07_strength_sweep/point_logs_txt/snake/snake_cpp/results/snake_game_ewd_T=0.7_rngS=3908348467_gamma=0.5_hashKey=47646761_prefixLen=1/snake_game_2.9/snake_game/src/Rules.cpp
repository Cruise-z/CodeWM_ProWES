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

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head = snake.GetPosition().front();
  
  // Check boundary collisions
  if (head.first < 0 || head.first >= map.kWidth ||
      head.second < 0 || head.second >= map.kHeight) {
    return true;
  }
  
  // Check self-collision (skip the head when checking)
  auto snake_positions = snake.GetPosition();
  for (size_t i = 1; i < snake_positions.size(); ++i) {
    if (snake_positions[i] == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  auto head = snake.GetPosition().front();
  
  // Get food position
  auto food_pos = food.GetPosition();
  
  // Check if head position matches food position
  return head == food_pos;
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    // Handle game over - in a real implementation, this might trigger a game over state
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Consume the current food
    food->Consume();
    
    // Generate new food
    food->Generate();
  }
}