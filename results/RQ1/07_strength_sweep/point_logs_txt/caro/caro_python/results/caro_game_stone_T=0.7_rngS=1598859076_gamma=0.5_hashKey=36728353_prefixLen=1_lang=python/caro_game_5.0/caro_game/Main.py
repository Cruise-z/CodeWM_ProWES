"""Entry point for the Caro game demo.

Executes the canonical nine-move sequence to demonstrate a horizontal win,
then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Run the canonical nine-move demo and return the resulting game state.
    
    Executes exactly nine moves in a horizontal line for Player X,
    followed by one move for Player O to complete the win condition.
    Returns the game object in its final state.
    """
    # Create a new game with default settings
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # Moves 1-8: Player X places stones horizontally
    for col in range(8):
        game.move(7, col)  # Place X at row 7, columns 0-7
    
    # Move 9: Player X wins by placing at (7, 8)
    game.move(7, 8)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final state
    final_game = run_demo()
    
    # Print the status as required
    print(f"Status: {final_game.status().value}")