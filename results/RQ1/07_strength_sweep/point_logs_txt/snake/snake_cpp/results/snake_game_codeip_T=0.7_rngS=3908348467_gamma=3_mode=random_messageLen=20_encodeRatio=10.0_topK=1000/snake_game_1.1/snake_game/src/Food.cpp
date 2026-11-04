#include "Food.h"
#include <random>

Food::Food(const Map& map) {
    generate(map);
}

void Food::generate(const Map& map) {
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> x_dist(0, map.get_width() - 1);
    std::uniform_int_distribution<> y_dist(0, map.get_height() - 1);
    
    position_ = {x_dist(gen), y_dist(gen)};
}

Position Food::get_position() const {
    return position_;
}

void Food::set_position(const Position& position) {
    position_ = position;
}