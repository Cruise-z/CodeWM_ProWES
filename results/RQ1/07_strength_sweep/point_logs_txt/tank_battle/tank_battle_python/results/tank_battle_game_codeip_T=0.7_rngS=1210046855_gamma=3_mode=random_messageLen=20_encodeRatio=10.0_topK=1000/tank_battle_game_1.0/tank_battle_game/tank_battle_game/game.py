"""
Game orchestration module for the tank battle game.

This module coordinates the game lifecycle by managing the tank,
projectile, collision detection, and game state updates.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Orchestrates the tank battle game lifecycle."""
    
    def __init__(self) -> None:
        """
        Initialize the game with its components.
        
        Creates instances of Tank, Projectile, Collision, and State
        to manage the game's core functionality.
        """
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        Executes the sequence of operations that make up a game tick:
        - Move the tank
        - Fire projectile
        - Move projectile
        - Interact with environment
        - Detect collisions
        - Update game state
        """
        # Move the tank
        self._tank.move()
        
        # Fire projectile
        self._tank.fire()
        
        # Move projectile
        self._projectile.move()
        
        # Interact with environment
        self._projectile.interact()
        
        # Detect collisions
        self._collision.detect()
        
        # Update game state
        self._state.update()