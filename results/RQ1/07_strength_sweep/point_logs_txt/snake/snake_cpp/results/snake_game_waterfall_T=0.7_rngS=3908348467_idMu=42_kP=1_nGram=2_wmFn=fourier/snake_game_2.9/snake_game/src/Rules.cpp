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
  // Check if snake head is out of bounds
  Position head = snake.GetHead();
  if (!map.IsInBounds(head)) {
    return true;
  }
  
  // Check if snake collides with itself
  if (snake.CheckSelfCollision()) {
    return true;
  }
  
  // No collision detected
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If food is not available, no consumption can occur
  if (!food.IsAvailable()) {
    return false;
  }
  
  // Get snake head position
  Position head = snake.GetHead();
  
  // Get food position
  Position food_pos = food.GetPosition();
  
  // Check if head position matches food position
  return (head.x == food_pos.x && head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check if game is already over
  if (is_game_over_) {
    return;
  }
  
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    is_game_over_ = true;
    return;
  }
  
  // Check if food is consumed
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Consume the food
    food->Consume();
    
    // Generate new food
    food->Generate(map, *snake);
  }
}