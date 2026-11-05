"""
Game orchestration module for the tank battle game.

This module handles the main game loop and coordinates between different
game components like tank, projectile, collision detection, and state management.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Main game class that orchestrates the game flow."""
    
    def __init__(self) -> None:
        """Initialize the game with all required components."""
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()
        
    def run(self) -> None:
        """Run the main game loop."""
        # In a real implementation, this would contain the actual game loop
        # For now, we'll just demonstrate the coordination between components
        self._tank.move()
        self._tank.fire()
        self._projectile.move()
        self._projectile.interact()
        self._collision.detect()
        self._state.update()
        
    @property
    def tank(self) -> Tank:
        """Get the tank instance."""
        return self._tank
        
    @property
    def projectile(self) -> Projectile:
        """Get the projectile instance."""
        return self._projectile
        
    @property
    def collision(self) -> Collision:
        """Get the collision detector instance."""
        return self._collision
        
    @property
    def state(self) -> State:
        """Get the state manager instance."""
        return self._state