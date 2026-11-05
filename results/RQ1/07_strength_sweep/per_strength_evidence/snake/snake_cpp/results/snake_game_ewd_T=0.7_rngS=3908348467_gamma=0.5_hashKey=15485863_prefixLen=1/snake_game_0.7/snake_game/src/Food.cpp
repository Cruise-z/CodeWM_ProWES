#include "Food.h"
#include <random>

Food::Food() : consumed_(false) {
    // Initialize with a default position
    position_ = {0, 0};
}

void Food::generate(const std::pair<int, int>& snake_head_position,
                    const std::vector<std::pair<int, int>>& snake_body_positions,
                    int map_width,
                    int map_height) {
    // Create a set of all occupied positions (snake head and body)
    std::set<std::pair<int, int>> occupied_positions;
    occupied_positions.insert(snake_head_position);
    
    for (const auto& segment : snake_body_positions) {
        occupied_positions.insert(segment);
    }
    
    // Generate a random position that doesn't overlap with the snake
    std::random_device rd;
    std::mt19937 gen(rd());
    std::uniform_int_distribution<> width_dist(0, map_width - 1);
    std::uniform_int_distribution<> height_dist(0, map_height - 1);
    
    bool valid_position = false;
    while (!valid_position) {
        position_ = {width_dist(gen), height_dist(gen)};
        
        // Check if position is not occupied
        if (occupied_positions.find(position_) == occupied_positions.end()) {
            valid_position = true;
        }
    }
    
    // Mark food as not consumed
    consumed_ = false;
}

void Food::consume() {
    consumed_ = true;
}

std::pair<int, int> Food::getPosition() const {
    return position_;
}

bool Food::isConsumed() const {
    return consumed_;
}