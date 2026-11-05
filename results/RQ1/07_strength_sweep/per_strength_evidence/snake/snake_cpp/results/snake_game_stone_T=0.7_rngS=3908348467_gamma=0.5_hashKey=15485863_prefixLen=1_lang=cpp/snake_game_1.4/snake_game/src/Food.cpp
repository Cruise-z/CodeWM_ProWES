#include "Food.h"

Food::Food()
    : position_{0, 0},
      is_consumed_(true) {  // Start as consumed so it gets generated on first use
}

void Food::Generate(Position position) {
    position_ = position;
    is_consumed_ = false;
}

Position Food::GetPosition() const {
    return position_;
}

void Food::Consume() {
    is_consumed_ = true;
}