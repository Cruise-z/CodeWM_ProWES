"""
Game orchestration module for the tank battle game.

This module handles the overall game lifecycle, coordinating between
the tank, projectiles, collision detection, and game state management.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Orchestrates the tank battle game by managing game components."""

    def __init__(self) -> None:
        """Initialize the game with default components."""
        self._tank: Tank = Tank()
        self._projectile: Optional[Projectile] = None
        self._collision: Collision = Collision()
        self._state: State = State()

    def run(self) -> str:
        """
        Run the main game loop.

        Returns:
            str: A message indicating the game has started.
        """
        # Initialize game state
        self._state.initialize()

        # Game loop
        running = True
        while running:
            # Process tank movement
            self._tank.move()

            # Check if tank fires
            if self._tank.should_fire():
                self._projectile = self._tank.fire()

            # Move projectile if exists
            if self._projectile:
                self._projectile.move()

            # Detect collisions
            if self._projectile:
                collision_detected = self._collision.detect(
                    self._tank, self._projectile
                )
                if collision_detected:
                    self._projectile.interact()
                    self._projectile = None  # Clear projectile after interaction

            # Update game state
            self._state.update()

            # Check if game should continue
            if self._state.is_game_over():
                running = False

        return "Game ended"