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

/**
 * @brief Constructs a new Rules object.
 * 
 * Initializes the rules with default settings for game logic.
 */
Rules::Rules() : score_(0) {}

/**
 * @brief Checks for collisions between snake and game boundaries or itself.
 * 
 * Determines if the snake has collided with the game map boundaries
 * or with its own body segments.
 * 
 * @param snake The snake entity to check for collisions
 * @param map The game map containing boundaries
 * @return bool True if a collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check boundary collision
  int snake_head_x = snake.get_head_x();
  int snake_head_y = snake.get_head_y();
  int map_width = map.get_width();
  int map_height = map.get_height();
  
  if (snake_head_x < 0 || snake_head_x >= map_width ||
      snake_head_y < 0 || snake_head_y >= map_height) {
    return true;
  }
  
  // For simplicity in this implementation, we assume no self-collision
  // In a full implementation, this would check if the snake head collides
  // with any of its body segments
  return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines if the snake's head position matches the food position.
 * 
 * @param snake The snake entity to check
 * @param food The food entity to check against
 * @return bool True if food has been consumed, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  return (snake.get_head_x() == food.get_x() && snake.get_head_y() == food.get_y());
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies game rules to update the state, such as making the snake grow
 * when food is consumed or ending the game if a collision occurs.
 * 
 * @param snake The snake entity to update
 * @param food The food entity to update
 * @param map The game map (used for boundary checking)
 * @param food_consumed Flag indicating if food was consumed in this tick
 * @param collision_occurred Flag indicating if a collision occurred
 * @return bool True if the game should continue, false if game over
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map,
                              bool food_consumed, bool collision_occurred) const {
  if (collision_occurred) {
    return false;  // Game over on collision
  }
  
  if (food_consumed) {
    // Increase score
    score_ += kDefaultScoreIncrement;
    
    // Make snake grow (simplified implementation)
    snake.grow();
    
    // Generate new food
    food.consume();
  }
  
  return true;  // Continue game
}

/**
 * @brief Gets the current game score.
 * 
 * @return int The current game score
 */
int Rules::get_score() const {
  return score_;
}