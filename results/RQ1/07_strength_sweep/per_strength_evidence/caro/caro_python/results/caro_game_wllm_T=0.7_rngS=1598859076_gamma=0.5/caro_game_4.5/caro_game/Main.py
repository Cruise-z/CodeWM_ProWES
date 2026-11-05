"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player

# Canonical nine-move sequence for horizontal win
CANONICAL_MOVES: Final[list[tuple[int, int]]] = [
    (7, 4),  # X
    (7, 5),  # O
    (7, 6),  # X
    (7, 7),  # O
    (7, 8),  # X
    (7, 9),  # O
    (7, 10), # X
    (7, 11), # O
    (7, 12), # X - wins
]

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    Returns:
        CaroGame: The game state after nine moves, which should result in X winning.
    """
    # Construct game with default 15x15 board and X starting
    game = CaroGame()
    
    # Execute the exact canonical sequence
    for row, col in CANONICAL_MOVES:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the demo and get the final state
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")