"""
Game orchestration module for the tank battle game.

This module manages the overall game lifecycle, coordinating between
tank, projectile, collision, and state management components.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """
    Main game class that orchestrates all game components.
    
    This class handles the game loop and coordinates interactions
    between different game entities.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game with all required components.
        
        Creates instances of Tank, Projectile, Collision, and State
        to manage the game state and behavior.
        """
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()
    
    def run(self) -> str:
        """
        Run the main game loop.
        
        Executes the game cycle by updating each component in order:
        - Tank movement
        - Tank firing
        - Projectile movement
        - Projectile interaction
        - Collision detection
        - Game state update
        
        Returns:
            str: A message indicating the game is running.
        """
        # Perform tank movement
        self._tank.move()
        
        # Perform tank firing
        self._tank.fire()
        
        # Move the projectile
        self._projectile.move()
        
        # Interact with the projectile
        self._projectile.interact()
        
        # Detect collisions
        self._collision.detect()
        
        # Update game state
        self._state.update()
        
        return "Game is running"