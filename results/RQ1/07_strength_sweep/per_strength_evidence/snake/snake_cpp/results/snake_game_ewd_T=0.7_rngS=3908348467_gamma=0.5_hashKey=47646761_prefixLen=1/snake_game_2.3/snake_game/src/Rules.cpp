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

Rules::Rules() : game_over_(false) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  if (snake.GetBody().empty()) {
    return false;
  }

  // Get the snake's head position
  Point head = snake.GetBody().front();
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding head itself)
  // We start from index 1 to skip the head
  for (size_t i = 1; i < snake.GetBody().size(); ++i) {
    if (head == snake.GetBody()[i]) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (snake.GetBody().empty() || !food.IsActive()) {
    return false;
  }
  
  // Get the snake's head position
  Point head = snake.GetBody().front();
  
  // Check if head position matches food position
  return head == food.GetPosition();
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    game_over_ = true;
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Consume the food
    food->Consume();
    
    // Generate new food
    food->Generate(map);
  }
}