#include "Map.h"

Map::Map() : bounds_({20, 20}) {}

Bounds Map::GetBounds() const {
    return bounds_;
}

bool Map::IsWithinBounds(const Position& position) const {
    return (position.x >= 0 && position.x < bounds_.width &&
            position.y >= 0 && position.y < bounds_.height);
}