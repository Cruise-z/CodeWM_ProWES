#ifndef PLAYER_H
#define PLAYER_H

// Forward declaration to avoid circular dependency
class Player {
public:
    // Place a mark at the specified position
    // Position should be between 0 and 8 (inclusive)
    // Returns true if placement was successful, false otherwise
    bool place_mark(int position);
};

#endif // PLAYER_H