"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal X win on the ninth move.
    The board setup is:
    Row 7: X . . . . . . . . . . . . . .
    Row 8: . . . . . . . . . . . . . . .

    Returns:
        The CaroGame instance after executing all nine moves.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute canonical nine-move sequence
    # Move 1: Player X places at (7, 0)
    game.move(7, 0)
    # Move 2: Player O places at (8, 0)  
    game.move(8, 0)
    # Move 3: Player X places at (7, 1)
    game.move(7, 1)
    # Move 4: Player O places at (8, 1)
    game.move(8, 1)
    # Move 5: Player X places at (7, 2)
    game.move(7, 2)
    # Move 6: Player O places at (8, 2)
    game.move(8, 2)
    # Move 7: Player X places at (7, 3)
    game.move(7, 3)
    # Move 8: Player O places at (8, 3)
    game.move(8, 3)
    # Move 9: Player X places at (7, 4) - This should win for X
    game.move(7, 4)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")