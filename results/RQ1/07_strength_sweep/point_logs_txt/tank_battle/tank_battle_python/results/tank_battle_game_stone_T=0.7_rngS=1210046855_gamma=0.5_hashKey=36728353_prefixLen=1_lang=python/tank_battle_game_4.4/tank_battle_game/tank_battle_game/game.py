"""
Game orchestration module for the tank battle game.

This module handles the overall game lifecycle, coordinating between
different game entities and systems such as tanks, projectiles,
collision detection, and state management.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Orchestrates the tank battle game lifecycle."""
    
    def __init__(self) -> None:
        """Initialize the game with its components."""
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()
    
    def run(self) -> None:
        """Run the main game loop.
        
        This method orchestrates the sequence of operations in each game tick,
        including tank movement, projectile handling, collision detection,
        and state updates.
        """
        # Example game loop structure
        # In a real implementation, this would contain actual game logic
        # and potentially a condition to break the loop
        
        # Move tank
        self._tank.move()
        
        # Fire projectile (if applicable)
        self._tank.fire()
        
        # Move projectile
        self._projectile.move()
        
        # Handle projectile interactions
        self._projectile.interact()
        
        # Detect collisions
        self._collision.detect()
        
        # Update game state
        self._state.update()