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
#include <functional>

/**
 * @brief Constructs a new Food instance.
 *
 * Initializes the food at a random position on the map.
 *
 * @param map The game map used to determine valid food positions
 */
Food::Food(const Map& map)
    : rng_(std::random_device{}()) {
    Generate(map, Snake{});
}

/**
 * @brief Generates new food at a random valid position.
 *
 * Places food at a position that doesn't collide with the snake's body.
 *
 * @param map The game map used to determine valid food positions
 * @param snake The snake whose body positions must be avoided
 */
void Food::Generate(const Map& map, const Snake& snake) {
    // Create a predicate to check if a position collides with snake
    auto is_collision = [&snake](const Position& pos) -> bool {
        const auto& body_positions = snake.GetBodyPositions();
        return std::any_of(body_positions.begin(), body_positions.end(),
                          [&pos](const Position& body_pos) {
                              return body_pos.x == pos.x && body_pos.y == pos.y;
                          });
    };

    // Generate random positions until we find one that doesn't collide
    std::uniform_int_distribution<int16_t> x_dist(0, map.GetWidth() - 1);
    std::uniform_int_distribution<int16_t> y_dist(0, map.GetHeight() - 1);

    Position candidate;
    do {
        candidate = Position(x_dist(rng_), y_dist(rng_));
    } while (is_collision(candidate) || !map.IsInside(candidate));

    position_ = candidate;
}

/**
 * @brief Gets the current position of the food.
 *
 * @return The food position as a Position object
 */
Position Food::GetPosition() const {
    return position_;
}

/**
 * @brief Consumes the food by moving it to a new position.
 *
 * @param map The game map used to determine valid food positions
 * @param snake The snake whose body positions must be avoided
 */
void Food::Consume(const Map& map, const Snake& snake) {
    Generate(map, snake);
}