#include "Food.h"
#include <algorithm>

Food::Food()
    : position_(-1, -1), exists_(false) {}

void Food::generate(int map_width, int map_height, const std::vector<Point>& snake_positions) {
    if (map_width <= 0 || map_height <= 0) {
        exists_ = false;
        return;
    }
    
    // Create a list of all possible positions
    std::vector<Point> possible_positions;
    for (int x = 0; x < map_width; ++x) {
        for (int y = 0; y < map_height; ++y) {
            possible_positions.emplace_back(x, y);
        }
    }
    
    // Remove positions occupied by the snake
    possible_positions.erase(
        std::remove_if(possible_positions.begin(), possible_positions.end(),
            [&snake_positions](const Point& pos) {
                return std::find(snake_positions.begin(), snake_positions.end(), pos) 
                    != snake_positions.end();
            }),
        possible_positions.end()
    );
    
    // If no valid positions left, don't generate food
    if (possible_positions.empty()) {
        exists_ = false;
        return;
    }
    
    // Randomly select a position from remaining valid positions
    std::random_device rd;
    std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis(0, static_cast<int>(possible_positions.size()) - 1);
    
    position_ = possible_positions[dis(gen)];
    exists_ = true;
}

bool Food::consume() {
    if (exists_) {
        exists_ = false;
        return true;
    }
    return false;
}

Point Food::getPosition() const {
    if (exists_) {
        return position_;
    }
    return {-1, -1};
}

bool Food::exists() const {
    return exists_;
}