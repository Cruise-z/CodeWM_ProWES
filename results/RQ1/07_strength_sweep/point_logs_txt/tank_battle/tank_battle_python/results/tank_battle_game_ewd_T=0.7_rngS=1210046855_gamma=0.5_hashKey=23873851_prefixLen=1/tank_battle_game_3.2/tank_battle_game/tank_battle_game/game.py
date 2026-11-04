"""Game orchestration module for the tank battle game."""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Orchestrates the tank battle game lifecycle."""
    
    def __init__(self) -> None:
        """Initialize the game with default entities."""
        self._tank = Tank()
        self._projectile: Optional[Projectile] = None
        self._collision = Collision()
        self._state = State()
    
    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: Game result message.
        """
        # Initialize game state
        self._state.update("start")
        
        # Tank movement and firing
        self._tank.move()
        self._tank.fire()
        
        # Projectile movement and interaction
        if self._tank.has_fired():
            self._projectile = Projectile()
            self._projectile.move()
            self._projectile.interact()
        
        # Collision detection
        if self._projectile:
            collision_detected = self._collision.detect(
                self._tank.get_position(), 
                self._projectile.get_position()
            )
            if collision_detected:
                self._state.update("hit")
                return "success"
        
        # Update game state
        self._state.update("running")
        
        return "success"