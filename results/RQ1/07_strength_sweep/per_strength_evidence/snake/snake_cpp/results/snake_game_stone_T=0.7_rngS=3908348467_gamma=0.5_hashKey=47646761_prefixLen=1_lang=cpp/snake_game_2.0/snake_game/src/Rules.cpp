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
  Point head = snake.GetPosition();
  
  // Check if head is out of bounds
  if (!map_.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  // We iterate through all body segments except the first (which is the head)
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    if (snake.GetBody()[i].x == head.x && snake.GetBody()[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If no food is present, no consumption can occur
  if (!food.IsPresent()) {
    return false;
  }
  
  // Get the snake's head position
  Point head = snake.GetPosition();
  
  // Get the food position
  Point food_pos = food.GetPosition();
  
  // Check if snake head is at the same position as food
  return (head.x == food_pos.x && head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake* snake, Food* food) const {
  // This method is responsible for updating the state of the snake and food
  // based on the current game conditions. It doesn't directly change state
  // but rather serves as a coordination point for other operations.
  
  // In a more complex implementation, this could handle:
  // - Updating scores
  // - Managing game timers
  // - Handling special power-ups
  // 
  // For now, it's a placeholder to demonstrate the concept of state updates
  // The actual game state changes are handled elsewhere in the system:
  // - Snake growth happens in Snake::Grow()
  // - Food consumption happens in Food::Consume()
  // - Collision detection happens in CheckCollision()
  // - Food regeneration happens in Food::Generate()
}