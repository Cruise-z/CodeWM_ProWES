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
  // Get the snake's head position
  auto head = snake.GetHeadPosition();
  
  // Check if head is outside the map boundaries
  if (!map.IsValidPosition(head[0], head[1])) {
    return true;
  }
  
  // Check if snake collides with itself
  // We skip the first element (head) as it's the same as the position we're checking
  auto body = snake.GetBody();  // This method needs to be added to Snake class
  
  // Iterate through the body segments (excluding head)
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i][0] == head[0] && body[i][1] == head[1]) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  auto head = snake.GetHeadPosition();
  
  // Get the food position
  auto food_pos = food.GetPosition();
  
  // Check if snake head is at the same position as food
  return (head[0] == food_pos[0] && head[1] == food_pos[1]);
}

bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    game_over_ = true;
    return false;
  }
  
  // Check if food is consumed
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Consume the food
    food->Consume();
    
    // Generate new food
    food->Generate();
  }
  
  return !game_over_;
}