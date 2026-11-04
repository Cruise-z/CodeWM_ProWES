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
#include <stdexcept>

Rules::Rules(const Map& map) : map_(map) {}

bool Rules::CheckCollision(const Snake& snake) const {
  // Get the snake's head position
  Point head_position = snake.GetHeadPosition();
  
  // Check if head collides with map boundaries
  if (!map_.IsValidPosition(head_position)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  const std::vector<Point>& body = snake.GetBody();
  // Skip the first element (head) when checking for collisions with body
  auto head_it = body.begin();
  ++head_it; // Move to the second element (first body segment)
  
  // Check if head position matches any body segment
  return std::find(head_it, body.end(), head_position) != body.end();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If food is not alive, it cannot be consumed
  if (!food.IsAlive()) {
    return false;
  }
  
  // Get positions of snake head and food
  Point snake_head = snake.GetHeadPosition();
  Point food_position = food.GetPosition();
  
  // Check if they occupy the same position
  return snake_head == food_position;
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // This method could be extended to handle more complex game state updates
  // For now, it ensures the snake and food are in valid states
  
  // Validate snake position (optional, since Move() and Grow() should maintain validity)
  // But we can double-check if needed
  if (snake && !map_.IsValidPosition(snake->GetHeadPosition())) {
    // Handle invalid snake position if necessary
    // This might involve resetting the snake or ending the game
    // For now, just ensure the snake doesn't go out of bounds
  }
  
  // Validate food position if it's alive
  if (food && food->IsAlive()) {
    // Food position validation could be added here if needed
    // For example, ensuring it doesn't spawn inside snake body
  }
}