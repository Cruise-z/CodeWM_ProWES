"""
Main entry point for the tank battle game.

This file serves as the runtime bootstrap for the tank battle game,
initializing the game components and starting the main game loop.
"""

from tank_battle_game.game import Game


def main() -> None:
    """Entry point for the tank battle game."""
    game = Game()
    game.run()


if __name__ == "__main__":
    main()