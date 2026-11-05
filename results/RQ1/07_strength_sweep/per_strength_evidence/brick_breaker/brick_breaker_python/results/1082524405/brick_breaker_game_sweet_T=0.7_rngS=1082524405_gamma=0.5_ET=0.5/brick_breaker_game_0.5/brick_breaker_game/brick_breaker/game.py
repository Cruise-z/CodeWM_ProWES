"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score systems throughout the game lifecycle.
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
    
    This class manages the game state, including the ball, paddle, bricks,
    and score tracking. It controls the game loop and handles interactions
    between game objects.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game objects
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 30
        )
        
        # Create bricks - 8 rows, 10 columns
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(8):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                points = 10 + (row * 5)
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))
        
        self.score = Score()
        self.score._total_bricks = len(self.bricks)
        
        # Game state
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and runs the game loop
        until the game ends (win or loss).
        """
        self.running = True
        
        while self.running:
            # Handle events (in a real implementation, this would process pygame events)
            # For this simplified version, we'll just simulate the game flow
            
            # Move the ball
            self.ball.move()
            
            # Move the paddle (in a real implementation, this would respond to input)
            # For demo purposes, we'll just move it left/right
            if self.ball.x < 0 or self.ball.x > self.screen_width:
                self.ball.bounce('horizontal')
            if self.ball.y < 0:
                self.ball.bounce('vertical')
                
            # Check for collisions
            self._check_collisions()
            
            # Update score
            self.score.update(self.bricks)
            
            # Check win/lose conditions
            if self.score.is_win(self.bricks):
                print("Congratulations! You won!")
                self.running = False
            elif self.score.is_loss(self.ball.y, self.screen_height):
                print("Game Over! The ball fell below the screen.")
                self.running = False

    def _check_collisions(self) -> None:
        """
        Check for collisions between the ball and other game objects.
        
        This method handles collisions with walls, paddle, and bricks.
        """
        # Wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Paddle collision
        paddle_rect = self.paddle.get_rect()
        ball_rect = (self.ball.x - self.ball.radius, self.ball.y - self.ball.radius,
                     self.ball.radius * 2, self.ball.radius * 2)
        
        if check_collision(paddle_rect, ball_rect):
            self.ball.bounce('vertical')
            
        # Brick collisions
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                ball_rect = (self.ball.x - self.ball.radius, self.ball.y - self.ball.radius,
                             self.ball.radius * 2, self.ball.radius * 2)
                
                if check_collision(brick_rect, ball_rect):
                    brick.destroy()
                    self.ball.bounce('vertical')
                    break  # Only handle one collision per frame for simplicity