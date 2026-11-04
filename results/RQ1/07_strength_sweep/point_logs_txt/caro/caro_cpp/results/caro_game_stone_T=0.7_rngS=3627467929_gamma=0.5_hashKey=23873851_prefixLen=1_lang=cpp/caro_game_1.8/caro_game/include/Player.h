#ifndef PLAYER_H
#define PLAYER_H

class Player {
public:
    Player() = default;
    ~Player() = default;
    
    // Place a mark at the specified position
    // Position should be between 0 and 8 (inclusive)
    void place_mark(int position);
};

#endif // PLAYER_H