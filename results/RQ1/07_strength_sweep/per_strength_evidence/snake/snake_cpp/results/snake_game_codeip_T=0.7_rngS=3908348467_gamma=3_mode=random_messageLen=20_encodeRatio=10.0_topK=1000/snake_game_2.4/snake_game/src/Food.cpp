#include "Food.h"
#include <random>

Food::Food() : position_{0, 0}, consumed_(true) {
    // Food is initially consumed to trigger generation on first use
}

void Food::generate(int map_width, int map_height) {
    // Create a random device and generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    
    // Create distributions for x and y coordinates
    std::uniform_int_distribution<> x_dist(0, map_width - 1);
    std::uniform_int_distribution<> y_dist(0, map_height - 1);
    
    // Generate random position
    position_ = {x_dist(gen), y_dist(gen)};
    consumed_ = false;
}

void Food::consume() {
    consumed_ = true;
}

Position Food::get_position() const {
    return position_;
}

bool Food::is_consumed() const {
    return consumed_;
}