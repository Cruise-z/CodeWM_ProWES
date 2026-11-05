"""Game orchestration module for the tank battle game."""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Orchestrates the tank battle game logic."""
    
    def __init__(self) -> None:
        """Initialize the game with default entities."""
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()
    
    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: Game result message.
        """
        # Initialize game state
        self._state.update(None)
        
        # Simulate game actions
        self._tank.move()
        self._tank.fire()
        self._projectile.move()
        self._projectile.interact()
        self._collision.detect()
        self._state.update(None)
        
        # Return success status
        return "success"