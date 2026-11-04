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

Rules::Rules() : is_game_over_(false) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check for boundary collision
  Position head = snake.GetHeadPosition();
  if (!map.IsValidPosition(head)) {
    return true;
  }
  
  // Check for self collision
  if (snake.HasSelfCollision()) {
    return true;
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsPresent()) {
    return false;
  }
  
  Position snake_head = snake.GetHeadPosition();
  Position food_position = food.Consume(); // This consumes the food
  
  // Check if snake head position matches food position
  return (snake_head.x == food_position.x && snake_head.y == food_position.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check if game is already over
  if (is_game_over_) {
    return;
  }
  
  // Check for collisions
  if (CheckCollision(snake, map)) {
    is_game_over_ = true;
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Snake grows automatically when food is consumed
    snake.Grow();
  }
}