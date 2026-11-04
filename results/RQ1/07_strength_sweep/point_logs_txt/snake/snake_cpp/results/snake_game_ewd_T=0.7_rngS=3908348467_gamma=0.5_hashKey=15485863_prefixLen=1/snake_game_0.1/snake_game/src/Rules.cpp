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

Rules::Rules(const Map& map) : map_(map) {}

bool Rules::checkCollision(const Snake& snake) const {
  // Check for self-collision
  return snake.checkSelfCollision();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if snake head is at the same position as food
  if (!food.isPresent()) {
    return false;
  }
  
  Position snake_head = snake.getHeadPosition();
  Position food_position = food.getPosition();
  
  return snake_head == food_position;
}

void Rules::updateGameState(Snake& snake, Food& food) const {
  // Check if food has been consumed
  if (checkFoodConsumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Generate new food
    food.generate(map_);
  }
}