"""
Game orchestration module for the tank battle game.

This module handles the main game loop and coordinates between
different game components like tank, projectile, collision detection,
and state management.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """
    Main game class that orchestrates the tank battle game.
    
    This class manages the game lifecycle, including initialization,
    game loop execution, and cleanup.
    """

    def __init__(self) -> None:
        """Initialize the game with default components."""
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method executes the core game logic in a continuous loop
        until the game is explicitly stopped.
        """
        # Initialize game state
        self._state.update()
        
        # Main game loop
        running = True
        while running:
            # Handle tank movement
            self._tank.move()
            
            # Handle tank firing
            self._tank.fire()
            
            # Update projectile position
            self._projectile.move()
            
            # Handle projectile interactions
            self._projectile.interact()
            
            # Detect collisions
            self._collision.detect()
            
            # Update game state
            self._state.update()
            
            # Simple condition to break loop for demonstration
            # In a real implementation, this would be based on game conditions
            if not self._state.is_running():
                running = False