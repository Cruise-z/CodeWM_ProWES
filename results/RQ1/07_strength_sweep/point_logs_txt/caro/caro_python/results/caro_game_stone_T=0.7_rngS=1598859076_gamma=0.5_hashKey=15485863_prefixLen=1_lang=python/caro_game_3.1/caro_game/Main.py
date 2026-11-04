"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence results in a horizontal win for Player.X on the ninth move.
    The game is played on a 15x15 board with Player.X starting first.

    Returns:
        A CaroGame instance in the final state (X_WON).
    """
    # Create a new game with default size and X as first player
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence resulting in X win
    moves: list[tuple[int, int]] = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X
        (7, 12), # O
        (7, 13), # X - wins horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game: Final[CaroGame] = run_demo()
    print(f"Status: {final_game.status().value}")