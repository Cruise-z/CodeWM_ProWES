"""
Game orchestration module for the tank battle game.

This module handles the overall game lifecycle, coordinating between
tank, projectile, collision, and state management components.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """
    Main game class that orchestrates the tank battle game.
    
    This class manages the game loop and coordinates all game components.
    """

    def __init__(self) -> None:
        """
        Initialize the game with all required components.
        """
        self.tank = Tank()
        self.projectile = Projectile()
        self.collision = Collision()
        self.state = State()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method orchestrates the game execution by calling
        the appropriate methods on game components in the correct order.
        """
        # Move the tank
        self.tank.move()
        
        # Fire projectile from tank
        self.tank.fire()
        
        # Move the projectile
        self.projectile.move()
        
        # Interact with environment
        self.projectile.interact()
        
        # Detect collisions
        self.collision.detect()
        
        # Update game state
        self.state.update()