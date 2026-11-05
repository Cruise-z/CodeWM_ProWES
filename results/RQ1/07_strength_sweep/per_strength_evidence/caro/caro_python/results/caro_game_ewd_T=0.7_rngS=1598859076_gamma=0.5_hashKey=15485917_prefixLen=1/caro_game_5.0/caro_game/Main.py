"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence
    # Move 1: Player X
    game.move(7, 3)  # (row, col) = (7, 3)
    # Move 2: Player O  
    game.move(6, 3)  # (row, col) = (6, 3)
    # Move 3: Player X
    game.move(7, 4)  # (row, col) = (7, 4)
    # Move 4: Player O
    game.move(6, 4)  # (row, col) = (6, 4)
    # Move 5: Player X
    game.move(7, 5)  # (row, col) = (7, 5)
    # Move 6: Player O
    game.move(6, 5)  # (row, col) = (6, 5)
    # Move 7: Player X
    game.move(7, 6)  # (row, col) = (7, 6)
    # Move 8: Player O
    game.move(6, 6)  # (row, col) = (6, 6)
    # Move 9: Player X - wins horizontally
    game.move(7, 7)  # (row, col) = (7, 7)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")