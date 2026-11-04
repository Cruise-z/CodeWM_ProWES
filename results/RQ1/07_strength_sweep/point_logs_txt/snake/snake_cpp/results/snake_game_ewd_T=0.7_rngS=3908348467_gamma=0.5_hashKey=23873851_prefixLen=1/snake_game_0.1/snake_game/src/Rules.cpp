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
#include <set>

bool Rules::CheckCollision(const Snake& snake) const {
  // Get the snake's head position
  Point head = snake.GetPosition();
  
  // Check if head is out of bounds
  if (!map_.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment
  std::vector<Point> body = snake.GetBody();
  
  // Skip the first element (head) when checking for collisions with body
  // We only need to check if head position matches any body segment
  for (size_t i = 1; i < body.size(); ++i) {
    if (head == body[i]) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  return food.IsConsumed(snake);
}

void Rules::UpdateGameState(Snake& snake, Food& food, bool& game_over) const {
  // Check for collision - if collision occurs, game is over
  if (CheckCollision(snake)) {
    game_over = true;
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Generate new food
    food.Generate(map_);
  }
}