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
#include <algorithm>
#include <stdexcept>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a random position on the map.
 * 
 * @param map The game map where food will be placed.
 */
Food::Food(const Map& map)
    : position_(0, 0),
      is_consumed_(true),  // Initially marked as consumed to trigger generation
      rng_(std::random_device{}()) {
    Generate(Snake(Point(0, 0)), map);  // Dummy snake for initial generation
}

/**
 * @brief Generates new food at a random position.
 * 
 * Places the food at a random location on the map that does not
 * overlap with the snake's current position.
 * 
 * @param snake The snake whose position should be avoided.
 * @param map The game map where food will be placed.
 */
void Food::Generate(const Snake& snake, const Map& map) {
    // If food is not consumed, don't generate new food
    if (!is_consumed_) {
        return;
    }

    // Create a list of all possible positions
    std::vector<Point> possible_positions;
    for (int x = 0; x < map.GetWidth(); ++x) {
        for (int y = 0; y < map.GetHeight(); ++y) {
            Point pos(x, y);
            // Skip positions that collide with the snake
            if (!map.IsCollision(pos, snake)) {
                possible_positions.push_back(pos);
            }
        }
    }

    // If no valid positions found, throw an exception
    if (possible_positions.empty()) {
        throw std::runtime_error("No valid positions available for food generation");
    }

    // Choose a random position from the valid ones
    std::uniform_int_distribution<size_t> dist(0, possible_positions.size() - 1);
    position_ = possible_positions[dist(rng_)];
    is_consumed_ = false;
}

/**
 * @brief Consumes the food.
 * 
 * This method is called when the snake eats the food. It marks
 * the food as consumed and prepares for generating new food.
 */
void Food::Consume() {
    is_consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The current position of the food.
 */
Point Food::GetPosition() const {
    return position_;
}

/**
 * @brief Checks if the food has been consumed.
 * 
 * @return true if the food has been consumed, false otherwise.
 */
bool Food::IsConsumed() const {
    return is_consumed_;
}