"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score while handling game state transitions.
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
    
    This class manages the game loop, updates game entities, handles
    collisions, and tracks the game state including score and lives.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800.0)
            screen_height: Height of the game screen (default: 600.0)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2
        )
        
        self.paddle = Paddle(
            x=screen_width / 2 - 40,
            y=screen_height - 30
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 60.0
        brick_height = 20.0
        brick_padding = 5.0
        brick_offset_x = (screen_width - (brick_cols * (brick_width + brick_padding))) / 2
        brick_offset_y = 50.0
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y))
        
        # Initialize score tracking
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and continuously updates
        the game entities until the game ends.
        """
        self.running = True
        
        # Main game loop
        while self.running:
            # Handle events (in a real implementation this would process pygame events)
            # For now we'll just simulate basic gameplay
            
            # Move the ball
            self.ball.move()
            
            # Move the paddle (in a real implementation this would respond to input)
            # For now we'll just move it to the right
            self.paddle.move('right', self.screen_width)
            
            # Check for collisions
            self._check_collisions()
            
            # Check game end conditions
            if self.score.is_game_won() or self.score.is_game_over():
                self.running = False

    def _check_collisions(self) -> None:
        """
        Check for collisions between game entities and handle responses.
        
        This method checks collisions between the ball and other entities
        and updates the game state accordingly.
        """
        # Check collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Check collision with paddle
        paddle_rect = {
            'x': self.paddle.x,
            'y': self.paddle.y,
            'width': self.paddle.width,
            'height': self.paddle.height
        }
        ball_rect = {
            'x': self.ball.x - self.ball.radius,
            'y': self.ball.y - self.ball.radius,
            'width': self.ball.radius * 2,
            'height': self.ball.radius * 2
        }
        
        if check_collision(paddle_rect, ball_rect):
            self.ball.bounce('vertical')
            
        # Check collision with bricks
        for brick in self.bricks:
            if brick.destroyed:
                continue
                
            brick_rect = {
                'x': brick.x,
                'y': brick.y,
                'width': brick.width,
                'height': brick.height
            }
            
            if check_collision(brick_rect, ball_rect):
                brick.destroy()
                self.score.update(brick.points, brick_destroyed=True)
                self.ball.bounce('vertical')
                break
                
        # Check if ball is lost (falls below screen)
        if self.ball.y > self.screen_height:
            self.score.lose_life()
            # Reset ball position
            self.ball.x = self.screen_width / 2
            self.ball.y = self.screen_height / 2
            # Reset ball speed
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0