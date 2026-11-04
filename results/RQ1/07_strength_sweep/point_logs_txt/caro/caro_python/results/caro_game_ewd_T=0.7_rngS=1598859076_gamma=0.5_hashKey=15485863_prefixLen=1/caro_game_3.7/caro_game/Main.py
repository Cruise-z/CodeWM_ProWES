"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence results in X winning with a horizontal line.
    Returns:
        CaroGame: The game instance in its final state.
    """
    # Create a new game with default settings
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence for a horizontal X win
    moves: List[tuple[int, int]] = [
        (7, 5),  # X first move
        (7, 6),  # O second move
        (7, 7),  # X third move
        (7, 8),  # O fourth move
        (7, 9),  # X fifth move
        (7, 4),  # O sixth move
        (7, 10), # X seventh move
        (7, 3),  # O eighth move
        (7, 11), # X ninth move - wins horizontally
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status once
    print(f"Status: {final_game.status().value}")