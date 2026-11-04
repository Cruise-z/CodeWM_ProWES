#include "Map.h"
#include <iostream>

Map::Map()
    : bounds_{20, 20} {  // Default map size 20x20
}

Bounds Map::GetBounds() const {
    return bounds_;
}

bool Map::IsInsideBounds(Position position) const {
    return (position.x >= 0 && position.x < bounds_.width &&
            position.y >= 0 && position.y < bounds_.height);
}