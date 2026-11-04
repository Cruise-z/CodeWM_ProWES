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

Rules::Rules(const Map& map) : map_(map) {}

bool Rules::CheckCollision(const Snake& snake) const {
  // Get the snake's head position
  Position head = snake.GetPosition();
  
  // Check if head is out of bounds
  if (!map_.IsWithinBounds({head.x, head.y})) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  auto body = snake.GetBody();
  // Skip the first element (head) when checking for collisions with body
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i].x == head.x && body[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  return food.IsConsumed(snake);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // This method is intended to update game state based on current conditions
  // For now, we'll just validate inputs and ensure they're not null
  if (!snake || !food) {
    return;
  }
  
  // Check for collision and end game if needed
  if (CheckCollision(*snake)) {
    // Game over logic would go here
    return;
  }
  
  // Check if food is consumed
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Generate new food
    food->Generate(map);
  }
}