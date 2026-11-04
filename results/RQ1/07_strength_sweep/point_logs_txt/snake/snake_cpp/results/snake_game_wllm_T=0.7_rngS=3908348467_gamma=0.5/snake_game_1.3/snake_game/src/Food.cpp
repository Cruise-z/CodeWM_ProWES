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

#include "Food.h"
#include <random>

/**
 * @brief Constructs a new Food instance.
 * 
 * @param position Initial position of the food
 */
Food::Food(const Position& position)
    : position_(position), is_available_(true) {}

/**
 * @brief Generates new food at a random position.
 * 
 * This method generates food at a new random position that does not
 * collide with the snake's current position.
 * 
 * @param snake Reference to the snake to avoid generating food on it
 * @param map Reference to the game map to ensure food is within bounds
 */
void Food::Generate(const Snake& snake, const Map& map) {
    if (is_available_) {
        // If food is already available, don't overwrite its position
        return;
    }
    
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> x_dist(0, static_cast<int>(map.GetWidth() - 1));
    std::uniform_int_distribution<> y_dist(0, static_cast<int>(map.GetHeight() - 1));
    
    Position new_position;
    bool valid_position = false;
    
    // Keep generating positions until we find one that's not on the snake
    // and is within map boundaries
    while (!valid_position) {
        new_position = Position(x_dist(gen), y_dist(gen));
        
        // Check if the new position is within map boundaries
        if (map.IsValidPosition(new_position)) {
            // Check if the new position is not on the snake
            bool on_snake = false;
            for (const auto& segment : snake.segments_) {
                if (segment.x == new_position.x && segment.y == new_position.y) {
                    on_snake = true;
                    break;
                }
            }
            
            if (!on_snake) {
                valid_position = true;
            }
        }
    }
    
    position_ = new_position;
    is_available_ = true;
}

/**
 * @brief Consumes the food.
 * 
 * Marks the food as consumed. Once consumed, the food cannot be consumed again.
 * 
 * @return True if the food was successfully consumed, false if already consumed
 */
bool Food::Consume() {
    if (is_available_) {
        is_available_ = false;
        return true;
    }
    return false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position of the food
 */
Position Food::GetPosition() const {
    return position_;
}

/**
 * @brief Checks if the food is currently available for consumption.
 * 
 * @return True if the food is available, false if it has been consumed
 */
bool Food::IsAvailable() const {
    return is_available_;
}