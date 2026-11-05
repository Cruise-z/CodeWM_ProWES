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

Rules::Rules() : game_running_(true) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head_position = snake.GetPosition().front();
  
  // Check if head collides with map boundaries
  if (!map.IsWithinBounds(head_position.first, head_position.second)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  auto body_segments = snake.GetPosition();
  // Remove the head from the body segments for collision check
  body_segments.erase(body_segments.begin());
  
  // Check if head position matches any body segment
  return std::any_of(body_segments.begin(), body_segments.end(),
                     [&head_position](const std::pair<int, int>& segment) {
                       return segment == head_position;
                     });
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If no food is available, no consumption can happen
  if (!food.IsAvailable()) {
    return false;
  }
  
  // Get the snake's head position
  auto head_position = snake.GetPosition().front();
  
  // Get the food position
  auto food_position = food.GetPosition();
  
  // Check if head position matches food position
  return head_position == food_position;
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    game_running_ = false;
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Consume the food
    food.Consume();
    
    // Grow the snake
    snake.Grow();
    
    // Generate new food
    food.Generate(map.GetWidth() - 1, map.GetHeight() - 1);
  }
  
  return game_running_;
}