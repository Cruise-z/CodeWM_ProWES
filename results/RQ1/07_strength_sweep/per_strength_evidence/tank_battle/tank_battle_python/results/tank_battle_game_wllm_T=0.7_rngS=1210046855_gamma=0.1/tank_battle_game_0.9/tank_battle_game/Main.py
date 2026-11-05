"""
Main entry point for the tank battle game.

This module serves as the runtime bootstrap for the tank battle game,
initializing the game components and starting the game loop.
"""

from tank_battle_game.game import Game


def main() -> None:
    """Main function to start the tank battle game."""
    game = Game()
    game.run()


if __name__ == "__main__":
    main()