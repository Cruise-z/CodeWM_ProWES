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
        """Create and position the bricks at the top of the screen."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball and wall collisions
        ball_rect = self.ball.get_rect()
        
        # Left and right wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
            
        # Top wall collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Bottom wall (ball lost)
        if self.ball.y + self.ball.radius >= self.screen_height:
            self.game_over = True
            return
            
        # Ball and paddle collision
        paddle_rect = self.paddle.get_rect()
        if check_collision(ball_rect, paddle_rect):
            self.ball.bounce(vertical=True)
            # Add some angle based on where the ball hits the paddle
            relative_x = (self.ball.x - (self.paddle.x + self.paddle.width / 2)) / (self.paddle.width / 2)
            self.ball.dx = relative_x * 5  # Adjust horizontal speed based on hit position
            
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    brick.destroy()
                    self.ball.bounce(vertical=True)
                    break  # Only handle one collision per frame
                    
    def _update_score(self) -> None:
        """Update the score based on destroyed bricks."""
        self.score.update(self.bricks)
        
        # Check for win condition
        if self.score.is_win():
            self.game_over = True
            self.won = True
            
    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: A message indicating the game result ("Win" or "Loss")
        """
        # Start with initial velocity
        self.ball.dx = 3.0
        self.ball.dy = -3.0
        
        while not self.game_over:
            # Handle collisions
            self._handle_collisions()
            
            # Update score
            self._update_score()
            
            # Move ball
            self.ball.move()
            
        # Return game result
        if self.won:
            return "Win"
        else:
            return "Loss"