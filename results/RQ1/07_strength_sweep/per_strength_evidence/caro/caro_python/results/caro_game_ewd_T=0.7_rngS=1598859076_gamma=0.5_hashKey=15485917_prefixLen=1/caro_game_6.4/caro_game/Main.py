"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win demonstration.
    
    Returns:
        The terminal CaroGame instance with X_WON status after nine moves.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute canonical九-move sequence
    # Move 1: X places at (7, 3) - horizontal
    game.move(7, 3)
    # Move 2: O places at (7, 4) - horizontal
    game.move(7, 4)
    # Move 3: X places at (7, 5) - horizontal
    game.move(7, 5)
    # Move 4: O places at (7, 6) - horizontal
    game.move(7, 6)
    # Move 5: X places at (7, 7) - horizontal
    game.move(7, 7)
    # Move 6: O places at (7, 0) - horizontal
    game.move(7, 0)
    # Move 7: X places at (7, 1) - horizontal
    game.move(7, 1)
    # Move 8: O places at (7, 2) - horizontal
    game.move(7, 2)
    # Move 9: X places at (7, 8) - horizontal wins (5 consecutive)
    game.move(7, 8)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")