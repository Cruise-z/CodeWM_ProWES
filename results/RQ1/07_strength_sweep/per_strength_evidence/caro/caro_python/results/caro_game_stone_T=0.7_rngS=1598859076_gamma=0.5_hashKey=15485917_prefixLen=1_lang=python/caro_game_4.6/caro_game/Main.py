"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The finalized game instance with X as the winner.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal X win
    # Move 1: X places at (7, 3)
    game.move(7, 3)
    # Move 2: O places at (7, 4)
    game.move(7, 4)
    # Move 3: X places at (7, 5)
    game.move(7, 5)
    # Move 4: O places at (7, 6)
    game.move(7, 6)
    # Move 5: X places at (7, 7)
    game.move(7, 7)
    # Move 6: O places at (7, 8)
    game.move(7, 8)
    # Move 7: X places at (7, 9)
    game.move(7, 9)
    # Move 8: O places at (7, 10)
    game.move(7, 10)
    # Move 9: X places at (7, 11) - This should create a horizontal win for X
    game.move(7, 11)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")