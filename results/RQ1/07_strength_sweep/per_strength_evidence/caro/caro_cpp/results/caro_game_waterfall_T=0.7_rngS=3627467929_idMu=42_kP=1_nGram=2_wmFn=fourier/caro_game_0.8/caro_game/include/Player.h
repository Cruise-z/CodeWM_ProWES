#ifndef PLAYER_H
#define PLAYER_H

// Forward declaration to avoid circular dependencies
class Player {
public:
    // Constructor
    Player();

    // Destructor
    ~Player();

    // Place a mark at the specified position
    // Parameter: position - the position where the mark should be placed
    // Returns: true if the mark was placed successfully, false otherwise
    bool place_mark(int position);
};

#endif // PLAYER_H