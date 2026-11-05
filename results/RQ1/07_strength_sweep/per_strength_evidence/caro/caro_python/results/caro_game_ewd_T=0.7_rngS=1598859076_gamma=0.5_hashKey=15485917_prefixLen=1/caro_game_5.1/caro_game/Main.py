"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal X win on the ninth move.
    The board setup is:
    Row 7: X . . . . . . . . . . . . . .
    Row 8: . . . . . . . . . . . . . . .
    ...
    Row 15: . . . . . . . . . . . . . . .

    The moves proceed horizontally from (7, 0) to (7, 8) for player X,
    with player O making moves between X moves to keep game in progress.

    Returns:
        The finalized CaroGame instance after the nine moves.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute canonical nine-move sequence
    # Move 1: X places at (7, 0)
    game.move(7, 0)
    # Move 2: O places at (8, 0)  
    game.move(8, 0)
    # Move 3: X places at (7, 1)
    game.move(7, 1)
    # Move 4: O places at (8, 1)
    game.move(8, 1)
    # Move 5: X places at (7, 2)
    game.move(7, 2)
    # Move 6: O places at (8, 2)
    game.move(8, 2)
    # Move 7: X places at (7, 3)
    game.move(7, 3)
    # Move 8: O places at (8, 3)
    game.move(8, 3)
    # Move 9: X places at (7, 4) - this creates a horizontal win for X
    game.move(7, 4)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")