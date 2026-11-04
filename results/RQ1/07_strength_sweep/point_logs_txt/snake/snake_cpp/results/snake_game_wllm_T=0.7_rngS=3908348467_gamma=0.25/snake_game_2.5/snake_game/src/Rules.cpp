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

Rules::Rules() : is_game_over_(false) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Point head = snake.GetPosition();
  
  // Check if head is outside the map boundaries
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any part of the snake's body (excluding head itself)
  std::vector<Point> segments = snake.GetSegments();
  for (size_t i = 1; i < segments.size(); ++i) {  // Start from index 1 to skip head
    if (segments[i].x == head.x && segments[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (food.IsConsumed()) {
    return false;
  }
  
  Point snake_head = snake.GetPosition();
  Point food_pos = food.GetPosition();
  
  return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

GameState Rules::UpdateGameState(const Snake& snake, const Food& food, const Map& map, GameState current_state) const {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    return GameState::kGameOver;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Food consumption triggers growth but doesn't change game state directly
    // Game state remains playing unless collision occurs
    return current_state;
  }
  
  // If no special conditions, keep playing
  return current_state;
}