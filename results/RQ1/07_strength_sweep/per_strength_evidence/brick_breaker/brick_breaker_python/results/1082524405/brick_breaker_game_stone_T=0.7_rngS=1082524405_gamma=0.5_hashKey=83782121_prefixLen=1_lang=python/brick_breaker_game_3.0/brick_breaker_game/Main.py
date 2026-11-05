"""
Main entry point for the Brick Breaker game.

This module serves as the runtime bootstrap for the game,
initializing and running the main game loop.
"""

from brick_breaker.game import Game


def main() -> str:
    """
    Main function to start the Brick Breaker game.

    Returns:
        str: A message indicating the game has started.
    """
    # Initialize and run the game
    game = Game()
    game.run()
    
    return "Game started successfully"


if __name__ == "__main__":
    main()