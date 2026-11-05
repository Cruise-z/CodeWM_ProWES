"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the ball, paddle,
bricks, and score while handling the main game loop and state transitions.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_paddle_collision, check_wall_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, updates game entities, and handles
    the game loop and win/loss conditions.
    """
    
    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0, 
                 paddle_width: float = 100.0, paddle_height: float = 15.0,
                 ball_radius: float = 10.0, brick_width: float = 75.0, brick_height: float = 20.0):
        """
        Initialize the game with default parameters.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
            paddle_width: Width of the paddle
            paddle_height: Height of the paddle
            ball_radius: Radius of the ball
            brick_width: Width of each brick
            brick_height: Height of each brick
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.paddle_width = paddle_width
        self.paddle_height = paddle_height
        self.ball_radius = ball_radius
        self.brick_width = brick_width
        self.brick_height = brick_height
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2,
            radius=ball_radius
        )
        
        self.paddle = Paddle(
            x=(screen_width - paddle_width) / 2,
            y=screen_height - 50,
            width=paddle_width,
            height=paddle_height
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.lives = 3
        self.game_over = False
        self.won = False

    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        rows = 5
        cols = 10
        padding = 5
        offset_x = 50
        offset_y = 50
        
        for row in range(rows):
            for col in range(cols):
                x = offset_x + col * (self.brick_width + padding)
                y = offset_y + row * (self.brick_height + padding)
                # Alternate colors for visual appeal (not implemented here)
                brick = Brick(x, y, self.brick_width, self.brick_height, points=10)
                self.bricks.append(brick)

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Wall collisions
        hit_left_or_right, hit_top_or_bottom = check_wall_collision(
            self.ball.x, self.ball.y, self.ball_radius,
            self.screen_width, self.screen_height
        )
        
        if hit_left_or_right:
            self.ball.bounce('horizontal')
        if hit_top_or_bottom:
            self.ball.bounce('vertical')
            
        # Paddle collision
        paddle_bounds = self.paddle.get_bounds()
        if check_paddle_collision(
            self.ball.x, self.ball.y, self.ball_radius,
            paddle_bounds[0], paddle_bounds[1], paddle_bounds[2], paddle_bounds[3]
        ):
            self.ball.bounce('vertical')
            
        # Brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_bounds = brick.get_bounds()
                if check_collision(
                    self.ball.x, self.ball.y, self.ball_radius,
                    brick_bounds[0], brick_bounds[1], brick_bounds[2], brick_bounds[3]
                ):
                    brick.destroy()
                    self.score.update(brick.points)
                    self.ball.bounce('vertical')
                    break  # Only handle one collision per frame

    def _check_game_state(self) -> None:
        """Check if the game has been won or lost."""
        # Check win condition
        destroyed_bricks = sum(1 for brick in self.bricks if brick.is_destroyed())
        if self.score.is_win(len(self.bricks), destroyed_bricks):
            self.won = True
            self.game_over = True
            
        # Check loss condition (ball falls below paddle)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.game_over = True
            else:
                # Reset ball position
                self.ball.x = self.screen_width / 2
                self.ball.y = self.screen_height / 2
                self.ball.speed_x = 5.0
                self.ball.speed_y = 5.0

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method continuously updates the game state and handles
        input until the game ends.
        """
        # In a real implementation, this would contain the pygame event loop
        # For now, we'll simulate a basic game cycle
        pass

    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving entities, checking collisions, and updating game state.
        """
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Check win/lose conditions
        self._check_game_state()

    def move_paddle(self, direction: str) -> None:
        """
        Move the paddle in the specified direction.
        
        Args:
            direction: String indicating movement direction ('left' or 'right')
        """
        self.paddle.move(direction, self.screen_width)