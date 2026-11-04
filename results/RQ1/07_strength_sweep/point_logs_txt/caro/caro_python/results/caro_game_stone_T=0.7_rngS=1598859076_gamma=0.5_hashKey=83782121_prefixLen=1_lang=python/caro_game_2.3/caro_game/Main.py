"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to produce a horizontal win for Player X on the
    ninth move. The game is played on a 15x15 board with Player X going first.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Construct game with default size (15) and first player X
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that leads to X win
    # These coordinates are chosen to create a horizontal line of 5 X's
    # on the first row (row 0) after the ninth move
    moves = [
        (0, 0),  # X move
        (1, 0),  # O move
        (0, 1),  # X move
        (1, 1),  # O move
        (0, 2),  # X move
        (1, 2),  # O move
        (0, 3),  # X move
        (1, 3),  # O move
        (0, 4),  # X move - this should create a horizontal win for X
    ]
    
    # Execute the moves
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")