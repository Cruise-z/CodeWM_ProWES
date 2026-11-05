"""
Game orchestration module for the tank battle game.

This module handles the overall game lifecycle, coordinating between
tank, projectile, collision, and state management components.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """
    Main game class that orchestrates the tank battle game.

    This class manages the game state, coordinates interactions between
    game entities, and controls the main game loop.
    """

    def __init__(self) -> None:
        """Initialize the game with default components."""
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()

    def run(self) -> None:
        """
        Run the main game loop.

        This method executes the core game logic including:
        - Tank movement
        - Tank firing
        - Projectile movement
        - Projectile interaction
        - Collision detection
        - Game state updates
        """
        # Initialize game state
        self._state.update()

        # Main game loop
        while True:
            # Handle tank movement
            self._tank.move()

            # Handle tank firing
            self._tank.fire()

            # Handle projectile movement
            self._projectile.move()

            # Handle projectile interaction
            self._projectile.interact()

            # Detect collisions
            self._collision.detect()

            # Update game state
            self._state.update()

            # Break condition (for testing purposes)
            # In a real implementation, this would check for game end conditions
            break