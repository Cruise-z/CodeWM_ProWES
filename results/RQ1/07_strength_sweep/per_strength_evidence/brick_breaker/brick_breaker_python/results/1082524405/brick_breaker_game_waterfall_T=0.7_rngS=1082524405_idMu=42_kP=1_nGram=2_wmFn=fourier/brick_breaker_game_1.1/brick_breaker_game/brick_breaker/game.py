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
    
    This class manages the game state, including the ball, paddle,
    bricks, and score, and controls the main game loop.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width (float): Width of the game screen. Defaults to 800.0.
            screen_height (float): Height of the game screen. Defaults to 600.0.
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
        brick_offset_x = 30.0
        brick_offset_y = 50.0
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                brick = Brick(x, y, brick_width, brick_height, 10)
                self.bricks.append(brick)
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.game_over = False
        self.game_won = False
        self.balls_lost = 0
        self.max_balls = 3

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method continuously updates the game state and handles
        user input until the game ends.
        """
        # In a real implementation, this would contain the pygame game loop
        # For now, we'll just simulate a basic run
        pass

    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the ball and paddle, checking collisions,
        and updating the score.
        """
        if self.game_over or self.game_won:
            return
            
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real implementation, this would respond to input)
        # For testing purposes, we'll just keep it stationary
        # self.paddle.move('left', self.screen_width)  # Example of how it might be called
        
        # Check wall collisions
        self._check_wall_collisions()
        
        # Check paddle collision
        self._check_paddle_collision()
        
        # Check brick collisions
        self._check_brick_collisions()
        
        # Check if ball is lost
        if self.ball.y > self.screen_height:
            self.balls_lost += 1
            if self.balls_lost >= self.max_balls:
                self.game_over = True
            else:
                # Reset ball position
                self.ball.x = self.screen_width / 2
                self.ball.y = self.screen_height / 2
                self.ball.speed_x = 5.0
                self.ball.speed_y = -5.0

    def _check_wall_collisions(self) -> None:
        """Check for collisions with screen walls and bounce accordingly."""
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
            
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')

    def _check_paddle_collision(self) -> None:
        """Check for collision between ball and paddle."""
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

    def _check_brick_collisions(self) -> None:
        """Check for collisions between ball and bricks."""
        bricks_to_destroy = []
        
        for brick in self.bricks:
            if brick.is_destroyed:
                continue
                
            brick_rect = {
                'x': brick.x,
                'y': brick.y,
                'width': brick.width,
                'height': brick.height
            }
            
            ball_rect = {
                'x': self.ball.x - self.ball.radius,
                'y': self.ball.y - self.ball.radius,
                'width': self.ball.radius * 2,
                'height': self.ball.radius * 2
            }
            
            if check_collision(brick_rect, ball_rect):
                bricks_to_destroy.append(brick)
                self.ball.bounce('both')
                self.score.update(brick.points)
                break  # Only handle one collision per frame for simplicity
        
        # Destroy bricks that collided
        for brick in bricks_to_destroy:
            brick.destroy()
        
        # Check win condition
        destroyed_count = sum(1 for brick in self.bricks if brick.is_destroyed)
        if self.score.is_win(destroyed_count, len(self.bricks)):
            self.game_won = True