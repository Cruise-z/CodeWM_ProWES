"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score while handling the overall game state.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, entity updates, collision detection,
    and score tracking.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (float): Width of the game screen, defaults to 800.0
            screen_height (float): Height of the game screen, defaults to 600.0
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2 - 40, screen_height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Set up paddle boundaries
        self.paddle.set_bounds(0, screen_width)
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Set initial ball velocity
        self.ball.dx = 3.0
        self.ball.dy = -3.0
        
    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball and wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Ball and paddle collision
        if check_collision(self.ball.get_rect(), self.paddle.get_rect()):
            self.ball.bounce(vertical=True)
            
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.get_rect(), brick.get_rect()):
                brick.destroy()
                self.ball.bounce(vertical=True)
                break  # Only handle one collision per frame
                
    def _update_entities(self) -> None:
        """Update positions of all game entities."""
        self.ball.move()
        self.paddle.move(0)  # No movement in this version
        
    def _check_game_state(self) -> bool:
        """
        Check if the game has ended (win or lose).
        
        Returns:
            bool: True if game should continue, False if game over
        """
        # Check win condition
        if self.score.is_win(len(self.bricks)):
            return False
            
        # Check loss condition (ball falls below paddle)
        if self.ball.y > self.screen_height:
            return False
            
        return True
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, updating entities,
        checking collisions, and managing the game state until
        the game ends.
        """
        # Simple game loop for demonstration
        # In a real implementation, this would integrate with pygame
        running = True
        while running:
            # Update game state
            self._update_entities()
            self._handle_collisions()
            
            # Update score
            self.score.update(self.bricks)
            
            # Check if game should continue
            running = self._check_game_state()
            
            # For demonstration purposes, we'll break after a few iterations
            # In a real implementation, this would run until pygame window closes
            break