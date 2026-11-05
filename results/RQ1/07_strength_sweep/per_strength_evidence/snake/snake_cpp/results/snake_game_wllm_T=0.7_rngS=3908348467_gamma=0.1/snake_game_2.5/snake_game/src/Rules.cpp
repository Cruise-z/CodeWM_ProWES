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
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <algorithm>

Rules::Rules() : is_running_(kDefaultIsRunning) {}

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  const auto& head = snake.get_head_position();
  
  // Check if head is outside map boundaries
  if (!map.is_within_bounds(head.first, head.second)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  const auto& body = snake.get_body_positions();
  for (size_t i = 1; i < body.size(); ++i) {  // Start from index 1 to skip head
    if (head == body[i]) {
      return true;
    }
  }
  
  return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  // Check if snake head position matches food position
  return snake.get_head_position() == food.get_position();
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // This method could be extended to handle more complex game state updates
  // For now, it mainly ensures the game continues running
  // Collision checking is handled separately by check_collision()
  
  // If food is consumed, the snake grows and new food is generated
  // This is handled in Game::run() rather than here to maintain separation of concerns
}