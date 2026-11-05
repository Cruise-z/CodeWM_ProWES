"""
Main entry point for the tank battle game.

This module serves as the runtime bootstrap for the tank battle game,
initializing the game components and starting the game loop.
"""

from tank_battle_game.game import Game


def main() -> None:
    """
    Main function to start the tank battle game.
    
    This function initializes the game and runs the main game loop.
    It serves as the entry point for the application.
    """
    # Initialize the game
    game = Game()
    
    # Start the game loop
    game.run()


if __name__ == "__main__":
    main()