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

#include "Map.h"
#include <iostream>
#include <algorithm>

Map::Map() : width_(20), height_(20) {}

Map::Map(int width, int height) 
    : width_(width), height_(height) {}

void Map::draw(const Snake& snake, const Food& food) const {
    // Create a grid to represent the map
    std::vector<std::vector<char>> grid(height_, std::vector<char>(width_, ' '));
    
    // Mark snake body segments (excluding head)
    auto segments = snake.get_segments();
    if (!segments.empty()) {
        // Mark all body segments except the head
        for (size_t i = 1; i < segments.size(); ++i) {
            const Point& seg = segments[i];
            if (is_within_bounds(seg)) {
                grid[seg.y][seg.x] = 'o';
            }
        }
        
        // Mark head
        Point head = snake.get_head();
        if (is_within_bounds(head)) {
            grid[head.y][head.x] = 'O';
        }
    }
    
    // Mark food if it exists
    if (food.exists()) {
        Point food_pos = food.get_position();
        if (is_within_bounds(food_pos)) {
            grid[food_pos.y][food_pos.x] = '*';
        }
    }
    
    // Draw top border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
    
    // Draw map content
    for (int y = 0; y < height_; ++y) {
        std::cout << "#";  // Left border
        for (int x = 0; x < width_; ++x) {
            std::cout << grid[y][x];
        }
        std::cout << "#";  // Right border
        std::cout << std::endl;
    }
    
    // Draw bottom border
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << std::endl;
}

int Map::get_width() const {
    return width_;
}

int Map::get_height() const {
    return height_;
}

bool Map::is_within_bounds(const Point& point) const {
    return point.x >= 0 && point.x < width_ && point.y >= 0 && point.y < height_;
}

bool Map::check_snake_collision(const Point& point, const Snake& snake) const {
    auto segments = snake.get_segments();
    return std::find(segments.begin(), segments.end(), point) != segments.end();
}