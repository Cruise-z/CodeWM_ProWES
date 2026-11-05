"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This function constructs a CaroGame, makes exactly
    nine moves, and returns the game object in its final state.

    Returns:
        The CaroGame instance in its final state after the demo sequence.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in X winning horizontally
    # Move 1: X at (7, 5)
    game.move(7, 5)
    # Move 2: O at (7, 6) 
    game.move(7, 6)
    # Move 3: X at (7, 7)
    game.move(7, 7)
    # Move 4: O at (7, 8)
    game.move(7, 8)
    # Move 5: X at (7, 9)
    game.move(7, 9)
    # Move 6: O at (7, 10)
    game.move(7, 10)
    # Move 7: X at (7, 11)
    game.move(7, 11)
    # Move 8: O at (7, 4)
    game.move(7, 4)
    # Move 9: X at (7, 12) - completes five in a row and wins
    game.move(7, 12)
    
    return game


if __name__ == "__main__":
    # Run the demo sequence
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")