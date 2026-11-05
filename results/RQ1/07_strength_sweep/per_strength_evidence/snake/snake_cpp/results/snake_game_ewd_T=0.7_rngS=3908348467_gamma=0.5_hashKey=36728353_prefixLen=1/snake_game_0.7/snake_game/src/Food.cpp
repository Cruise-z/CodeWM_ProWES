#include "Food.h"
#include <random>

Food::Food()
    : position_({0, 0}),
      available_(false) {
}

std::pair<int, int> Food::Generate(const Map& map) {
    // Generate random position within map boundaries
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> x_dist(0, map.GetWidth() - 1);
    std::uniform_int_distribution<> y_dist(0, map.GetHeight() - 1);
    
    position_ = {x_dist(gen), y_dist(gen)};
    available_ = true;
    
    return position_;
}

void Food::Consume() {
    available_ = false;
}

bool Food::IsAvailable() const {
    return available_;
}

std::pair<int, int> Food::GetPosition() const {
    return position_;
}