"""
Main entry point for the tank battle game.

This module serves as the runtime bootstrap for the tank battle game,
initializing the game components and starting the game loop.
"""

from tank_battle_game.game import Game


def main() -> str:
    """
    Main entry point for the tank battle game.
    
    Initializes the game and runs the main game loop.
    
    Returns:
        str: A success message indicating the game has started.
    """
    # Initialize the game
    game = Game()
    
    # Start the game loop
    game.run()
    
    return "Game started successfully"


if __name__ == "__main__":
    main()