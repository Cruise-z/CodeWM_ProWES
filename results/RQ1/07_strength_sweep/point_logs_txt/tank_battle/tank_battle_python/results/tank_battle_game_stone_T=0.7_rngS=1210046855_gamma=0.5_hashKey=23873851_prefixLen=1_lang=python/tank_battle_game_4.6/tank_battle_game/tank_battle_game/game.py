"""Game orchestration module for the tank battle game."""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Orchestrates the game lifecycle, managing tanks, projectiles, collisions, and state."""
    
    def __init__(
        self,
        tank: Optional[Tank] = None,
        projectile: Optional[Projectile] = None,
        collision: Optional[Collision] = None,
        state: Optional[State] = None
    ) -> None:
        """Initialize the game with optional components.
        
        Args:
            tank: Optional pre-created tank instance.
            projectile: Optional pre-created projectile instance.
            collision: Optional pre-created collision detector.
            state: Optional pre-created state manager.
        """
        self._tank = tank or Tank()
        self._projectile = projectile or Projectile()
        self._collision = collision or Collision()
        self._state = state or State()
    
    def run(self) -> None:
        """Run the main game loop.
        
        This method orchestrates the sequence of operations in each game tick:
        - Update tank movement
        - Handle tank firing
        - Update projectile movement
        - Check for collisions
        - Update game state
        """
        # Example game loop - in a real implementation this would be more complex
        # and likely include a proper game loop with timing controls
        self._tank.move()
        self._tank.fire()
        self._projectile.move()
        self._projectile.interact()
        self._collision.detect()
        self._state.update()