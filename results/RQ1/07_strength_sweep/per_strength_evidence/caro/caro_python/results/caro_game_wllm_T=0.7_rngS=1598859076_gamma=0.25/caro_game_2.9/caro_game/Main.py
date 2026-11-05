"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import NoReturn

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. The game state is returned after all moves are executed.

    Returns:
        The CaroGame instance in its final state after the demo sequence.
    """
    # Construct game with default size and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in X win
    # Positions are chosen to create a horizontal line of 5 in the middle row
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - wins horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


def main() -> NoReturn:
    """Run the demo and print the final game status."""
    game = run_demo()
    print(f"Status: {game.status().value}")
    exit(0)


if __name__ == "__main__":
    main()