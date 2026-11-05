"""
Game orchestration module for the tank battle game.

This module implements the main game lifecycle, coordinating between
tank, projectile, collision detection, and state management components.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Main game class that orchestrates the game lifecycle."""
    
    def __init__(self) -> None:
        """
        Initialize the game with all required components.
        
        Sets up the tank, projectile, collision detector, and state manager.
        """
        self._tank: Tank = Tank()
        self._projectile: Optional[Projectile] = None
        self._collision: Collision = Collision()
        self._state: State = State()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method coordinates the execution of game components in each cycle,
        including tank movement, projectile handling, collision detection, and
        state updates.
        """
        # Example game loop logic - in a real implementation this would be more complex
        # and likely include a proper game loop with timing control
        
        # Move the tank
        self._tank.move()
        
        # Fire projectile (if applicable)
        self._projectile = self._tank.fire()
        
        # Move projectile if it exists
        if self._projectile:
            self._projectile.move()
            
        # Detect collisions
        if self._projectile:
            collision_result = self._collision.detect(
                self._tank, 
                self._projectile
            )
            
            # Interact with projectile if there's a collision
            if collision_result:
                self._projectile.interact()
        
        # Update game state
        self._state.update(self._tank, self._projectile)