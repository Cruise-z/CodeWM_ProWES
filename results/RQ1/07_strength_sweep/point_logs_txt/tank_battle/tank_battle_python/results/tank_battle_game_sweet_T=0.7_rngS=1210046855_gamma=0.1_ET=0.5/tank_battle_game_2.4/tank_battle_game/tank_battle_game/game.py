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
    """Orchestrates the tank battle game by managing game components."""
    
    def __init__(self) -> None:
        """
        Initialize the game with all required components.
        
        Creates instances of Tank, Projectile, Collision, and State
        to manage the game state and interactions.
        """
        self.tank = Tank()
        self.projectile = Projectile()
        self.collision = Collision()
        self.state = State()
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method orchestrates the game flow by calling the appropriate
        methods on game components in the correct sequence.
        """
        # Move the tank
        self.tank.move()
        
        # Fire projectile from tank
        self.tank.fire()
        
        # Move the projectile
        self.projectile.move()
        
        # Interact with environment (e.g., hit walls)
        self.projectile.interact()
        
        # Detect collisions
        self.collision.detect()
        
        # Update game state
        self.state.update()