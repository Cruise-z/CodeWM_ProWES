#ifndef PLAYER_H
#define PLAYER_H

class Player {
public:
    Player();
    ~Player();
    
    // Place a mark at the specified position
    // Returns true if successful, false otherwise
    bool place_mark(int position);
};

#endif // PLAYER_H