#include "Food.h"
#include <algorithm>
#include <random>

Food::Food() : position_(-1, -1), exists_(false) {}

void Food::generate(int map_width, int map_height, const std::vector<Point>& snake_positions) {
    if (map_width <= 0 || map_height <= 0) {
        exists_ = false;
        return;
    }
    
    // Create a set of all snake positions for quick lookup
    std::set<Point> snake_positions_set(snake_positions.begin(), snake_positions.end());
    
    // Initialize random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> x_dist(0, map_width - 1);
    std::uniform_int_distribution<> y_dist(0, map_height - 1);
    
    // Keep generating until we find a position not occupied by the snake
    int attempts = 0;
    const int max_attempts = map_width * map_height; // Safety limit
    
    do {
        position_ = {x_dist(gen), y_dist(gen)};
        attempts++;
    } while (snake_positions_set.find(position_) != snake_positions_set.end() && 
             attempts < max_attempts);
    
    // If we couldn't find a valid position, don't place food
    if (attempts >= max_attempts) {
        exists_ = false;
        return;
    }
    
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