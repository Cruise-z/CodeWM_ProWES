#include "Map.h"
#include <iostream>

Map::Map() {
    // Initialize the grid with empty spaces
    grid_.resize(HEIGHT, std::vector<char>(WIDTH, ' '));
}

void Map::Draw(const Snake& snake, const Food& food) const {
    // Create a copy of the grid to draw on
    std::vector<std::vector<char>> display_grid = grid_;
    
    // Draw the snake
    auto snake_body = snake.GetBody();
    for (size_t i = 0; i < snake_body.size(); ++i) {
        const Position& pos = snake_body[i];
        if (i == 0) {
            // Head of the snake
            display_grid[pos.y][pos.x] = 'O';
        } else {
            // Body of the snake
            display_grid[pos.y][pos.x] = 'o';
        }
    }
    
    // Draw the food
    Position food_pos = food.GetPosition();
    display_grid[food_pos.y][food_pos.x] = '*';
    
    // Print the grid
    for (int y = 0; y < HEIGHT; ++y) {
        for (int x = 0; x < WIDTH; ++x) {
            std::cout << display_grid[y][x];
        }
        std::cout << std::endl;
    }
}

bool Map::IsWithinBounds(const Position& pos) const {
    return (pos.x >= 0 && pos.x < WIDTH && pos.y >= 0 && pos.y < HEIGHT);
}

bool Map::IsCollisionWithWall(const Position& pos) const {
    return !IsWithinBounds(pos);
}

int Map::GetWidth() const {
    return WIDTH;
}

int Map::GetHeight() const {
    return HEIGHT;
}