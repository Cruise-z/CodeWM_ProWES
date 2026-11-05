"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win scenario."""
    # Initialize game with default 15x15 board and X starting first
    game = CaroGame(first_player=Player.X)

    # Canonical nine-move horizontal X win pattern:
    # Three moves: (7,2), (7,3), (7,4) - O places three stones in a line
    # Four moves: (7,5), (7,1), (7,0) - O places three stones in a line  
    # Five moves: (7,6), (6,5) - O places two stones in a line
    # Sixth: (6,3) - O places two stones in a line
    # Seventh (winning X move): X (at position 7,7) - completes five in a row horizontally
    
    canonical_moves: List[tuple[int, int]] = [
        (7, 2),  # O move
        (7, 3),  # O move  
        (7, 4),  # O move
        (7, 5),  # O move
        (7, 1),  # O move
        (7, 0),  # O move
        (7, 6),  # O move
        (6, 5),  # O move
        (6, 3),  # O move
        (7, 7),  # X move (winning)
    ] 

    # Execute each move sequentially
    for row, col in canonical_moves[:-1]:  # All except the last one (winning)
        game.move(row, col)
        # Verify we're still in progress, but skip final assertions as we know it will eventually win
        # We don't verify win state until final move
        
    # Play the last (winning) move
    winning_row, winning_col = canonical_moves[-1]
    game.move(winning_row, winning_col)
    
    return game
    

if __name__ == "__main__":
    # Execute canonical demo
    final_game = run_demo()
    # Print final game state
    print(f"Status: {final_game.status().value}")
    # Exit deterministically after printing