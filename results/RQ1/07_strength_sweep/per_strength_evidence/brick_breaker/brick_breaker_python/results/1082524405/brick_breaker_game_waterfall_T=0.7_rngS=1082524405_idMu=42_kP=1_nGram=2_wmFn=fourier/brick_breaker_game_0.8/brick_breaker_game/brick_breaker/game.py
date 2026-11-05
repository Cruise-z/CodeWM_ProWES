"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the ball, paddle,
bricks, and score while handling the main game loop.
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
    
    This class manages the game state, updates game objects, and handles
    the main game loop including collision detection and scoring.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen (default: 800.0)
            screen_height: Height of the game screen (default: 600.0)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game objects
        self.ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2,
            radius=10.0,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        self.paddle = Paddle(
            x=screen_width / 2 - 50.0,
            y=screen_height - 50.0,
            width=100.0,
            height=15.0,
            speed=8.0
        )
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 80.0
        brick_height = 30.0
        brick_padding = 5.0
        start_x = brick_padding
        start_y = 50.0
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal (not implemented here)
                brick = Brick(x, y, brick_width, brick_height, 10)
                self.bricks.append(brick)
        
        # Initialize score
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method starts the game and continues until the game ends.
        It handles updating game objects, checking collisions, and rendering.
        """
        self.running = True
        while self.running:
            self._update()
            self._check_collisions()
            self.score.update(self.bricks)
            
            # Check win condition
            if self.score.is_win():
                self.running = False
                break
            
            # In a real implementation, this would check for loss condition
            # For now, we'll just continue until win or manually stopped

    def _update(self) -> None:
        """
        Update all game objects positions.
        
        This method updates the ball and paddle positions and handles
        boundary checking for the ball.
        """
        # Move the ball
        self.ball.move()
        
        # Handle ball collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Handle ball collision with bottom (loss condition)
        if self.ball.y + self.ball.radius >= self.screen_height:
            # In a full implementation, this would trigger a loss
            # For now, we'll just stop the game
            self.running = False

    def _check_collisions(self) -> None:
        """
        Check for collisions between game objects.
        
        This method checks collisions between the ball and paddle,
        and between the ball and bricks.
        """
        # Get rectangles for collision checking
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        # Check collision with paddle
        if check_collision(ball_rect, paddle_rect):
            self.ball.bounce('vertical')
        
        # Check collision with bricks
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    self.ball.bounce('vertical')
                    brick.destroy()