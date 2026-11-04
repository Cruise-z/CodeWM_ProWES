"""
Game orchestration module for the tank battle game.

This module handles the overall game lifecycle, coordinating between
the tank, projectile, collision detection, and game state management.
"""

from typing import Optional

from .tank import Tank
from .projectile import Projectile
from .collision import Collision
from .state import State


class Game:
    """Orchestrates the tank battle game by managing game components."""

    def __init__(self) -> None:
        """
        Initialize the game with all required components.
        
        Creates instances of Tank, Projectile, Collision, and State
        to manage the game's core functionality.
        """
        self.tank: Tank = Tank()
        self.projectile: Projectile = Projectile()
        self.collision: Collision = Collision()
        self.state: State = State()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method orchestrates the sequence of operations in each game tick:
        - Move the tank
        - Fire projectile (if needed)
        - Move the projectile
        - Detect collisions
        - Update game state
        """
        # Move the tank
        self.tank.move()
        
        # Fire projectile (simplified for this example)
        self.tank.fire()
        
        # Move the projectile
        self.projectile.move()
        
        # Interact with environment
        self.projectile.interact()
        
        # Detect collisions
        collision_detected = self.collision.detect()
        
        # Update game state based on events
        self.state.update(collision_detected)