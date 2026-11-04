"""Game orchestration module for the tank battle game."""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Orchestrates the tank battle game lifecycle."""
    
    def __init__(self) -> None:
        """Initialize the game with default entities and systems."""
        self.tank = Tank()
        self.projectile = Projectile()
        self.collision = Collision()
        self.state = State()
    
    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: Game result message.
        """
        # Initialize game state
        self.state.update("start")
        
        # Simulate game actions
        self.tank.move()
        self.tank.fire()
        self.projectile.move()
        self.projectile.interact()
        self.collision.detect()
        self.state.update("running")
        
        # Check game end conditions
        if self.state.is_game_over():
            self.state.update("game_over")
            return "success"
        
        # Update game state
        self.state.update("end")
        return "success"