"""
Game orchestration module for the tank battle game.

This module handles the main game loop and coordinates between
different game components like tanks, projectiles, collision detection,
and state management.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Main game class that orchestrates the game flow."""

    def __init__(self) -> None:
        """
        Initialize the game with default components.
        
        Creates instances of tank, projectile, collision detector,
        and state manager.
        """
        self.tank = Tank()
        self.projectile = Projectile()
        self.collision = Collision()
        self.state = State()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method orchestrates the sequence of operations
        during a game tick including tank movement, firing,
        projectile movement, collision detection, and state updates.
        """
        # Move the tank
        self.tank.move()
        
        # Fire projectile (if applicable)
        self.tank.fire()
        
        # Move the projectile
        self.projectile.move()
        
        # Interact with environment
        self.projectile.interact()
        
        # Detect collisions
        self.collision.detect()
        
        # Update game state
        self.state.update()