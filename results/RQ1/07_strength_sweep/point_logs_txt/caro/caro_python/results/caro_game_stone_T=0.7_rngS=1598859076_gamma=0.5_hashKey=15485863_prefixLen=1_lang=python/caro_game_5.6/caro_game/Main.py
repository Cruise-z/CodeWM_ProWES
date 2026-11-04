"""Entry point for the Caro game demonstrating the canonical nine-move sequence."""

from typing import Final
from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The demo performs nine moves in a row that result in X winning horizontally.
    The exact sequence is:
    1. X plays (7, 7)
    2. O plays (7, 6)
    3. X plays (7, 8)
    4. O plays (7, 5)
    5. X plays (7, 9)
    6. O plays (7, 4)
    7. X plays (7, 10)
    8. O plays (7, 3)
    9. X plays (7, 11) - wins

    Returns:
        A CaroGame instance in X_WON status after exactly nine moves.
        
    Raises:
        GameOverError: If any move is attempted after game ends.
        InvalidMoveError: If any move is out of bounds or on occupied cell.
    """
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Perform canonical moves that result in X win horizontally
    moves: Final[list[tuple[int, int]]] = [
        (7, 7),  # X
        (7, 6),  # O
        (7, 8),  # X
        (7, 5),  # O
        (7, 9),  # X
        (7, 4),  # O
        (7, 10), # X
        (7, 3),  # O
        (7, 11), # X - wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game: Final[CaroGame] = run_demo()
    print(f"Status: {final_game.status().value}")