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
#include <stdexcept>

/**
 * @brief Construct a new Rules object.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules() : is_game_running_(true) {}

/**
 * @brief Check for collisions between the snake and game boundaries or itself.
 * 
 * This method determines if the snake has collided with the map boundaries
 * or with its own body, which should end the game.
 * 
 * @param snake The snake instance to check for collisions.
 * @param map The game map to check boundaries against.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Point head_pos = snake.get_head_position();
    
    // Check if head is outside map boundaries
    if (!map.is_within_bounds(head_pos)) {
        return true;
    }
    
    // Check if head collides with any body segment (excluding the head itself)
    auto body_positions = snake.get_body_positions();
    // Remove the head from body positions for collision check
    if (body_positions.size() > 1) {
        auto body_without_head = body_positions;
        body_without_head.erase(body_without_head.begin()); // Remove head
        
        // Check if head position matches any body segment
        if (std::find(body_without_head.begin(), body_without_head.end(), head_pos) 
            != body_without_head.end()) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Check if the snake has consumed food.
 * 
 * This method verifies if the snake's head is at the same position as the food.
 * 
 * @param snake The snake instance to check.
 * @param food The food instance to compare positions with.
 * @return true if food has been consumed, false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    // Check if food is available and snake head is at food position
    if (food.is_available()) {
        Point head_pos = snake.get_head_position();
        Point food_pos = food.get_position();
        
        return (head_pos.first == food_pos.first && head_pos.second == food_pos.second);
    }
    
    return false;
}

/**
 * @brief Update the game state based on current conditions.
 * 
 * This method applies game rules to transition the game from one state to another.
 * For example, it may trigger snake growth when food is consumed or end the game
 * when a collision occurs.
 * 
 * @param snake The snake instance to update.
 * @param food The food instance to update.
 * @param map The game map for boundary checking.
 * @return true if the game should continue, false if the game has ended.
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (check_collision(snake, map)) {
        is_game_running_ = false;
        return false;
    }
    
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(snake, map.get_width(), map.get_height());
    }
    
    return is_game_running_;
}