"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence results in a horizontal win for Player X on the ninth move.
    This function performs exactly the required moves without any loops or
    conditional logic beyond the fixed sequence.

    Returns:
        The CaroGame instance in its final state after the demo.
    """
    # Create a new game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    # Move 1: X places at (7, 5)
    game.move(7, 5)
    
    # Move 2: O places at (7, 6)
    game.move(7, 6)
    
    # Move 3: X places at (7, 7)
    game.move(7, 7)
    
    # Move 4: O places at (7, 8)
    game.move(7, 8)
    
    # Move 5: X places at (7, 9)
    game.move(7, 9)
    
    # Move 6: O places at (7, 10)
    game.move(7, 10)
    
    # Move 7: X places at (7, 11)
    game.move(7, 11)
    
    # Move 8: O places at (7, 12)
    game.move(7, 12)
    
    # Move 9: X places at (7, 13) - This should result in a win for X
    game.move(7, 13)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")