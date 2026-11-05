"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player.X
    on the ninth move. The game state is returned after all moves are executed.
    """
    # Construct a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # Moves are chosen to create a horizontal line of 5 X's
    # Positions: (7, 0) through (7, 4) for X, then (7, 5) for O, etc.
    moves = [
        (7, 0),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 4),  # X - wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")