#include "Food.h"

Food::Food() : consumed_(true) {}  // Start as consumed to trigger generation on first use

void Food::Generate(const Position& position) {
    position_ = position;
    consumed_ = false;
}

Position Food::GetPosition() const {
    return position_;
}

bool Food::IsConsumed() const {
    return consumed_;
}

void Food::Consume() {
    consumed_ = true;
}