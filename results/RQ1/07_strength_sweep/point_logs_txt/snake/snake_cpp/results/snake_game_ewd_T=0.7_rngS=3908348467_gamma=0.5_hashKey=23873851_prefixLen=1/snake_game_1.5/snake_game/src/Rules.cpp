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

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rule engine with default settings. The rules engine
 * does not depend on specific game state but provides methods to evaluate
 * the current state against game rules.
 */
Rules::Rules() {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Determines whether the snake's head position is invalid due to:
 * - Collision with its own body
 * - Collision with the map boundaries
 * 
 * @param snake The snake to check for collisions
 * @param map The game map to check boundaries against
 * @return true if a collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Position head = snake.get_head_position();
    
    // Check if head is outside the map boundaries
    if (!map.is_valid_position(head)) {
        return true;
    }
    
    // Check if head collides with any body segment (excluding the head itself)
    std::vector<Position> body = snake.get_body();
    // Skip the first element (head) when checking for collisions
    auto body_it = body.begin() + 1;
    for (; body_it != body.end(); ++body_it) {
        if (head.x == body_it->x && head.y == body_it->y) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines whether the snake's head position matches the food's position,
 * indicating that the snake has eaten the food.
 * 
 * @param snake The snake to check for food consumption
 * @param food The food to check against
 * @return true if food was consumed, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    // Check if food is active and snake head position matches food position
    if (!food.is_active()) {
        return false;
    }
    
    Position head = snake.get_head_position();
    Position food_pos = food.get_position();
    
    return (head.x == food_pos.x && head.y == food_pos.y);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method applies the game rules to transition the game from its
 * current state to the next state. It handles actions like:
 * - Making the snake grow when food is consumed
 * - Generating new food after consumption
 * - Ending the game if a collision occurs
 * 
 * @param snake The snake whose state may change
 * @param food The food whose state may change
 * @param map The game map (used for boundary checking)
 * @param game_over Reference to a boolean flag indicating game over state
 */
void Rules::update_game_state(Snake& snake, Food& food, const Map& map, bool& game_over) const {
    // Check for collisions first
    if (check_collision(snake, map)) {
        game_over = true;
        return;
    }
    
    // Check if food was consumed
    if (check_food_consumption(snake, food)) {
        // Make snake grow
        snake.grow();
        
        // Consume current food
        food.consume();
        
        // Generate new food
        food.generate();
    }
}