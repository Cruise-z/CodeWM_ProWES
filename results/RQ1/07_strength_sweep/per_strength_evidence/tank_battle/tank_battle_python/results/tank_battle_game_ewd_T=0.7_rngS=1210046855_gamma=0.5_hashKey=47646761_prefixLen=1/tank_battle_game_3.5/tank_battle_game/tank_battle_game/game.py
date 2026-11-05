"""
Game orchestration module for the tank battle game.

This module manages the overall game lifecycle, coordinating between
tank, projectile, collision, and state components.
"""

from typing import Optional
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
        to manage the game state and interactions.
        """
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()
    
    def run(self) -> Optional[str]:
        """
        Run the main game loop.
        
        This method executes the primary game logic in a continuous loop
        until the game ends. It handles tank movement, firing, projectile
        movement, collision detection, and state updates.
        
        Returns:
            Optional[str]: A string indicating the game result or None if
                          the game continues running.
        """
        # Game loop
        while True:
            # Handle tank movement
            self._tank.move()
            
            # Handle tank firing
            self._tank.fire()
            
            # Update projectile position
            self._projectile.move()
            
            # Handle projectile interactions
            self._projectile.interact()
            
            # Detect collisions
            collision_result = self._collision.detect()
            
            # Update game state based on collisions
            self._state.update(collision_result)
            
            # Check for game end conditions
            if self._state.is_game_over():
                return "Game Over"
            
            # Break condition for demo purposes
            # In a real implementation, this would be replaced with proper game end logic
            break
            
        return None