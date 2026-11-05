"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player.X on the ninth move.
    This function is designed to be deterministic and headless.

    Returns:
        The CaroGame instance in its final state after the demo sequence.
    """
    # Create a new game with default 15x15 board and Player.X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence for Player.X
    # Move 1: Player X at (7, 4)
    game.move(7, 4)
    # Move 2: Player O at (7, 3) 
    game.move(7, 3)
    # Move 3: Player X at (7, 5)
    game.move(7, 5)
    # Move 4: Player O at (7, 2)
    game.move(7, 2)
    # Move 5: Player X at (7, 6)
    game.move(7, 6)
    # Move 6: Player O at (7, 1)
    game.move(7, 1)
    # Move 7: Player X at (7, 7)
    game.move(7, 7)
    # Move 8: Player O at (7, 0)
    game.move(7, 0)
    # Move 9: Player X at (7, 8) - completes five in a row horizontally
    game.move(7, 8)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final game status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")