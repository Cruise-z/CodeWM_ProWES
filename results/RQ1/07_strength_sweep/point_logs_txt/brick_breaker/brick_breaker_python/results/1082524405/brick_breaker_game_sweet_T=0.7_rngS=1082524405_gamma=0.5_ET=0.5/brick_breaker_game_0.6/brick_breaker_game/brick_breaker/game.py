"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state.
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
    
    This class manages the game entities (ball, paddle, bricks),
    handles game logic (movement, collisions, scoring), and controls
    the main game loop.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 30
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = (screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y))
        
        # Initialize score tracking
        self.score = Score()
        
        # Game state
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, updating positions,
        checking collisions, and handling game events until the game ends.
        """
        self.running = True
        
        while self.running:
            # Handle input (in a real implementation, this would come from pygame events)
            # For now, we'll simulate paddle movement
            
            # Update ball position
            self.ball.move()
            
            # Update paddle position (simulated movement)
            # In a real game, this would respond to keyboard input
            self.paddle.move('left', self.screen_width)
            
            # Check collisions
            self._check_collisions()
            
            # Update score
            self.score.update(self.bricks)
            
            # Check win/lose conditions
            if self.score.is_win(self.bricks):
                print("Congratulations! You've won!")
                self.running = False
            elif self.score.is_loss(self.ball.y, self.screen_height):
                print("Game Over! The ball fell below the screen.")
                self.running = False

    def _check_collisions(self) -> None:
        """
        Check for collisions between the ball and other game objects.
        
        This method handles collisions with walls, paddle, and bricks.
        """
        # Wall collisions (left/right)
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
            
        # Wall collisions (top)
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
                if check_collision(brick_rect, ball_rect):
                    brick.destroy()
                    self.ball.bounce('vertical')
                    break  # Only handle one collision per frame for simplicity