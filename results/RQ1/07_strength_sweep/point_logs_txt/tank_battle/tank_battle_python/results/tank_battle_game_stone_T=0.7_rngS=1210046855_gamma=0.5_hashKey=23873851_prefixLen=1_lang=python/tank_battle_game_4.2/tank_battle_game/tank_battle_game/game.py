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
            tank: Optional Tank instance to use. Defaults to a new Tank.
            projectile: Optional Projectile instance to use. Defaults to a new Projectile.
            collision: Optional Collision instance to use. Defaults to a new Collision.
            state: Optional State instance to use. Defaults to a new State.
        """
        self._tank = tank or Tank()
        self._projectile = projectile or Projectile()
        self._collision = collision or Collision()
        self._state = state or State()
    
    def run(self) -> None:
        """Run the main game loop.
        
        This method orchestrates the sequence of operations in each game cycle:
        - Move the tank
        - Fire projectile
        - Move the projectile
        - Interact with environment
        - Detect collisions
        - Update game state
        """
        # Example game loop - in a real implementation this would be more complex
        # and might include input handling, rendering, timing, etc.
        self._tank.move()
        self._tank.fire()
        self._projectile.move()
        self._projectile.interact()
        self._collision.detect()
        self._state.update()