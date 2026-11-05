"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence results in X winning with a horizontal line.
    Returns:
        CaroGame: The game object in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for a horizontal X win
    # These coordinates assume a 15x15 board with 0-indexed rows/columns
    moves: List[tuple[int, int]] = [
        (7, 0),  # X first move
        (8, 0),  # O
        (7, 1),  # X second move
        (8, 1),  # O
        (7, 2),  # X third move
        (8, 2),  # O
        (7, 3),  # X fourth move
        (8, 3),  # O
        (7, 4),  # X fifth move (winning move)
    ]
    
    # Apply each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status once as required
    print(f"Status: {final_game.status().value}")