"""
Main entry point for the tank battle game.

This module provides the primary execution point for the tank battle game.
It initializes the game components and runs the main game loop.
"""

from tank_battle_game.game import Game


def main() -> str:
    """Run the main game loop.
    
    Returns:
        str: A success message indicating the game has started.
    """
    # Initialize the game
    game = Game()
    
    # Run the game
    game.run()
    
    return "Game started successfully"


if __name__ == "__main__":
    main()