"""
Game orchestration module for the tank battle game.

This module handles the overall game lifecycle, coordinating between
tank, projectile, collision detection, and state management components.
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
        to manage the game state and behavior.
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
        # Example game loop - in a real implementation this would be more complex
        # and likely involve a proper game loop with timing control
        
        # Move the tank
        self.tank.move()
        
        # Fire projectile (example condition)
        if self.tank.can_fire():
            self.projectile.fire(self.tank.get_position())
        
        # Move the projectile
        self.projectile.move()
        
        # Detect collisions
        collision_result = self.collision.detect(
            self.tank.get_position(), 
            self.projectile.get_position()
        )
        
        # Interact with projectile (handle hit or miss)
        self.projectile.interact(collision_result)
        
        # Update game state
        self.state.update(collision_result)
        
        # In a real game, this would continue in a loop until game ends
        # For this simplified version, we just perform one cycle of operations