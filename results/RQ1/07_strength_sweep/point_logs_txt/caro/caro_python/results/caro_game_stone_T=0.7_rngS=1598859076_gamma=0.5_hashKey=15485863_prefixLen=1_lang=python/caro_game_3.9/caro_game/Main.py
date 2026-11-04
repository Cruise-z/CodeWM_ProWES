"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence forms a horizontal win for Player X on the ninth move.
    Returns:
        The game object in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence resulting in horizontal X win
    # Move coordinates: (row, col)
    moves: Final[list[tuple[int, int]]] = [
        (7, 7),  # X first move
        (7, 6),  # O second move
        (7, 8),  # X third move
        (7, 5),  # O fourth move
        (7, 9),  # X fifth move
        (7, 4),  # O sixth move
        (7, 10), # X seventh move
        (7, 3),  # O eighth move
        (7, 11), # X ninth move - horizontal win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")