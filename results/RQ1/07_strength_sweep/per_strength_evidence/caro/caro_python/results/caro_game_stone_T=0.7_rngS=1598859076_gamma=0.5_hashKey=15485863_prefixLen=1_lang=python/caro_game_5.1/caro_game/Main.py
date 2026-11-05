"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The canonical sequence is designed to produce a horizontal win for X
    on the ninth move. This sequence is:
    - X plays (7, 0) through (7, 4) - horizontal win condition
    - O responds with (7, 5) - blocking attempt
    - X plays (7, 1) through (7, 3) - completing the line
    
    Returns:
        CaroGame: The game object in its final state after nine moves.
    """
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Canonical eight moves that set up the winning condition
    moves: Final[list[tuple[int, int]]] = [
        (7, 0), (7, 5), (7, 1), (7, 6), 
        (7, 2), (7, 7), (7, 3), (7, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # The ninth move that wins for X
    game.move(7, 4)
    
    return game


if __name__ == "__main__":
    final_game: Final[CaroGame] = run_demo()
    print(f"Status: {final_game.status().value}")