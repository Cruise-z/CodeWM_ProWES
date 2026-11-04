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

Rules::Rules() : is_running_(true) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Snake::Position head = snake.GetHeadPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if snake collides with itself
  // We need to check if the head position matches any body segment (excluding the head itself)
  std::vector<Snake::Position> body_positions = snake.GetBodyPositions();
  
  // Remove the head from the body positions for comparison
  if (!body_positions.empty()) {
    body_positions.erase(body_positions.begin());
  }
  
  // Check if head position matches any body segment
  return std::find(body_positions.begin(), body_positions.end(), head) != body_positions.end();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If food is not present, it cannot be consumed
  if (!food.IsPresent()) {
    return false;
  }
  
  // Get the snake's head position
  Snake::Position head = snake.GetHeadPosition();
  
  // Get the food's position
  Food::Position food_pos = food.GetPosition();
  
  // Check if head position matches food position
  return head == food_pos;
}

bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    is_running_ = false;
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Generate new food
    food->Generate(map.GetWidth(), map.GetHeight());
  }
  
  return is_running_;
}