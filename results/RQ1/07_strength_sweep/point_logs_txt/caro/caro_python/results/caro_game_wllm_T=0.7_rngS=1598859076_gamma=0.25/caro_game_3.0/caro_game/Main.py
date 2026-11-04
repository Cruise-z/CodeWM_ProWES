"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player X on the ninth move.
    This function performs exactly the required moves without any loops or conditionals
    beyond the fixed sequence.

    Returns:
        The game state after the nine moves have been executed.
    """
    # Create a new game with default size (15) and X as the first player
    game = CaroGame(first_player=Player.X)

    # Execute the canonical nine-move sequence
    # Move 1: X at (7, 4) - Row 7, Col 4
    game.move(7, 4)
    
    # Move 2: O at (7, 5) - Row 7, Col 5
    game.move(7, 5)
    
    # Move 3: X at (7, 6) - Row 7, Col 6
    game.move(7, 6)
    
    # Move 4: O at (7, 7) - Row 7, Col 7
    game.move(7, 7)
    
    # Move 5: X at (7, 8) - Row 7, Col 8
    game.move(7, 8)
    
    # Move 6: O at (7, 9) - Row 7, Col 9
    game.move(7, 9)
    
    # Move 7: X at (7, 10) - Row 7, Col 10
    game.move(7, 10)
    
    # Move 8: O at (7, 11) - Row 7, Col 11
    game.move(7, 11)
    
    # Move 9: X at (7, 12) - Row 7, Col 12
    game.move(7, 12)

    # Print final status
    print(f"Status: {game.status().value}")

    return game


if __name__ == "__main__":
    run_demo()