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

namespace snake_game {

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Get snake head position
  auto head_position = snake.get_head_position();
  
  // Check if head position is outside map boundaries
  if (!map.is_valid_position(head_position)) {
    return true;
  }
  
  // Check if snake collides with itself
  // We skip the head since it's always at the front
  auto body = snake.get_body();  // This would need to be added to Snake class
  for (size_t i = 1; i < body.size(); ++i) {
    if (positions_equal(head_position, body[i])) {
      return true;
    }
  }
  
  return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  // Check if snake head is at the same position as food
  return positions_equal(snake.get_head_position(), food.get_position());
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check if food was consumed
  if (check_food_consumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Mark food as consumed
    food.consume();
    
    // Generate new food at a different position
    food.generate(map.get_width(), map.get_height());
  }
}

bool Rules::positions_equal(const std::pair<int, int>& pos1,
                            const std::pair<int, int>& pos2) const {
  return pos1.first == pos2.first && pos1.second == pos2.second;
}

}  // namespace snake_game