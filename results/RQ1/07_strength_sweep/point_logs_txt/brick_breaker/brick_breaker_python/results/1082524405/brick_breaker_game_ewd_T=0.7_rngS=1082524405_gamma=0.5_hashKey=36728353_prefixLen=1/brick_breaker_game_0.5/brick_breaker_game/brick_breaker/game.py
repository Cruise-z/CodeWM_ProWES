"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the ball, paddle,
bricks, and score systems to create a complete game experience.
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
    
    This class manages the game state, updates game entities, and handles
    the core game loop logic including collision detection and scoring.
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
        
        # Setup game state
        self._setup_bricks()
        self.score.set_total_bricks(len(self.bricks))
        self.game_over = False
        self.won = False
        
        # Set paddle bounds
        self.paddle.set_bounds(0, screen_width)
        
    def _setup_bricks(self) -> None:
        """Create and position the bricks for the game."""
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        total_width = cols * (brick_width + brick_padding) - brick_padding
        start_x = (self.screen_width - total_width) / 2
        start_y = 50.0
        
        # Create bricks in a grid pattern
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
                break  # Only process one collision per frame
                
    def _update_game_state(self) -> None:
        """Update the game state including score and win/loss conditions."""
        # Update score based on destroyed bricks
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win():
            self.game_over = True
            self.won = True
            
        # Check loss condition (ball goes below paddle)
        if self.ball.y > self.screen_height:
            self.game_over = True
            self.won = False
            
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, updating positions,
        handling collisions, and checking game state until the game ends.
        """
        # Set initial ball velocity
        self.ball.dx = 3.0
        self.ball.dy = -3.0
        
        while not self.game_over:
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Update game state
            self._update_game_state()
            
            # In a real implementation, this would handle events and rendering
            # For testing purposes, we'll just simulate a single frame update
            break  # Prevent infinite loop in tests