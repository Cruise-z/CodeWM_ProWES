"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence."""
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal X win sequence
    # Position: (7, 0) through (7, 8) for player X
    moves: List[tuple[int, int]] = [(7, 0), (7, 2), (7, 3), (7, 4), (7, 5), 
                                   (7, 6), (7, 7), (7, 8), (7, 1)]
    
    # Execute moves
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print single status line
    print(f"Status: {final_game.status().value}")