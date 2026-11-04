"""Entry point for the Caro game demonstration."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration sequence.

    Returns:
        The final game state after nine moves.
    """
    # Construct game with default size (15) and first player X
    game = CaroGame(first_player=Player.X)
    
    # Execute exactly the canonical nine-move sequence that results in X winning
    # Horizontal win pattern: X at (7, 0) through (7, 4) forming line of 5
    moves: List[tuple[int, int]] = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print result
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")