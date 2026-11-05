"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal line of five X stones starting at (7, 3),
    then places O stones to block and eventually completes the win on the ninth move.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X starting first
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence:
    # 1. X at (7, 3) - first stone in potential line
    game.move(7, 3)
    
    # 2. O at (7, 5) - blocking
    game.move(7, 5)
    
    # 3. X at (7, 4) - extend line
    game.move(7, 4)
    
    # 4. O at (7, 6) - blocking
    game.move(7, 6)
    
    # 5. X at (7, 7) - extend line
    game.move(7, 7)
    
    # 6. O at (7, 8) - blocking
    game.move(7, 8)
    
    # 7. X at (7, 9) - extend line
    game.move(7, 9)
    
    # 8. O at (7, 10) - blocking
    game.move(7, 10)
    
    # 9. X at (7, 11) - completes 5-in-a-row horizontally!
    game.move(7, 11)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")