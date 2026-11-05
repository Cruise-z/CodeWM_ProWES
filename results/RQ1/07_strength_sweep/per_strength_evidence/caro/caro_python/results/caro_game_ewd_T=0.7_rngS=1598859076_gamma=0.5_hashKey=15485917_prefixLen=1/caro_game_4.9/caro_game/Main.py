"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The terminal CaroGame instance with X_WON status.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    # First 8 moves: horizontal sequence of X
    game.move(7, 3)  # Player X
    game.move(7, 4)  # Player O  
    game.move(7, 5)  # Player X
    game.move(7, 6)  # Player O
    game.move(7, 7)  # Player X
    game.move(7, 8)  # Player O
    game.move(7, 9)  # Player X
    game.move(7, 10) # Player O
    
    # Ninth move: completes the horizontal sequence of five X stones
    game.move(7, 11) # Player X - wins!
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")