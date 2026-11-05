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

bool Rules::checkCollision(const Snake& snake) const {
  // Check if snake head collides with any body segment
  Position head = snake.getHeadPosition();
  
  // Iterate through all body segments except the head
  for (size_t i = 1; i < snake.getBody().size(); ++i) {
    if (head == snake.getBody()[i]) {
      return true;
    }
  }
  
  // Check if snake head is out of bounds
  return !map_.isValidPosition(head);
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
  Position head = snake.getHeadPosition();
  return food.isAtPosition(head);
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) const {
  // This method is currently a placeholder as the actual game state updates
  // are handled in the Game::run() loop. However, it's included here to
  // maintain the interface contract and allow for future expansion.
  // The actual logic for handling food consumption and snake growth is
  // implemented in Game::run() for simplicity in this implementation.
}