"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win demonstration.

    Returns:
        The finalized game instance after the nine moves.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    # First three moves: horizontal X row
    game.move(7, 3)
    game.move(6, 3)
    game.move(7, 4)
    
    # Next three moves: horizontal X row 
    game.move(6, 4)
    game.move(7, 5)
    game.move(6, 5)
    
    # Final three moves: horizontal X row (completing line of 5)
    game.move(7, 6)
    game.move(6, 6)
    game.move(7, 7)  # This should complete a horizontal line of 5 for X
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")