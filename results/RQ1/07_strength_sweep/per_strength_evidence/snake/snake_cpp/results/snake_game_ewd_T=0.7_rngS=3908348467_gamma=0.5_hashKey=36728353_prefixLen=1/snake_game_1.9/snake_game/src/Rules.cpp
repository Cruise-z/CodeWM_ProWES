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

Rules::Rules()
    : is_running_(true) {
  // Initialize rules engine with default settings
}

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
  // Check if snake head collides with map boundaries
  if (!map.isValidPosition(snake.getX(), snake.getY())) {
    return true;
  }
  
  // In a full implementation, we would also check for self-collision
  // For now, we assume no self-collision detection in this simplified version
  return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if snake head position matches food position
  return (snake.getX() == food.getX() && snake.getY() == food.getY());
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for food consumption
  if (checkFoodConsumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Consume the food
    food.consume();
    
    // Generate new food
    food.generate(map);
  }
  
  // Check for collisions
  if (checkCollision(snake, map)) {
    // End the game
    is_running_ = false;
  }
}