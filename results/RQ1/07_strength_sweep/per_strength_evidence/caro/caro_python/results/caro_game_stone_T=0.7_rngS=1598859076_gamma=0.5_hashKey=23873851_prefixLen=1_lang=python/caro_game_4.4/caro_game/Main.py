"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The final game state after executing the demo moves.
    """
    # Create a new game with default 15x15 board and X starting first
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence for X
    # Positions: (row, col) for a horizontal line
    moves: List[tuple[int, int]] = [
        (7, 3),  # X first move
        (7, 4),  # O second move
        (7, 2),  # X third move
        (7, 5),  # O fourth move
        (7, 1),  # X fifth move
        (7, 6),  # O sixth move
        (7, 0),  # X seventh move
        (7, 7),  # O eighth move
        (7, 8),  # X ninth move - creates horizontal line of 5
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final game status as requested
    print(f"Status: {final_game.status().value}")