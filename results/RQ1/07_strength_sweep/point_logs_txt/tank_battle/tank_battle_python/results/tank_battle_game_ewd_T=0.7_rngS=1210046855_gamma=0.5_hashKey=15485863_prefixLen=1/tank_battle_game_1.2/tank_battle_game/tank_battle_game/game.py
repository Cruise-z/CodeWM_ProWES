"""
Game orchestration module for the tank battle game.

This module handles the main game loop and coordinates between
different game components such as tanks, projectiles, collision detection,
and game state management.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Main game class that orchestrates the tank battle game."""
    
    def __init__(self) -> None:
        """
        Initialize the game with all required components.
        
        Sets up the tank, projectile, collision detector, and state manager.
        """
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method coordinates the execution of game components
        in each iteration of the game loop.
        """
        # Example game loop - in a real implementation this would be more complex
        # and likely include input handling, rendering, etc.
        running = True
        
        while running:
            # Move tank
            self._tank.move()
            
            # Fire projectile (example)
            self._tank.fire()
            
            # Move projectile
            self._projectile.move()
            
            # Handle projectile interaction
            self._projectile.interact()
            
            # Detect collisions
            collision_result = self._collision.detect()
            
            # Update game state
            self._state.update(collision_result)
            
            # Simple exit condition for demonstration
            # In a real game, this would be based on game conditions
            if not running:
                break