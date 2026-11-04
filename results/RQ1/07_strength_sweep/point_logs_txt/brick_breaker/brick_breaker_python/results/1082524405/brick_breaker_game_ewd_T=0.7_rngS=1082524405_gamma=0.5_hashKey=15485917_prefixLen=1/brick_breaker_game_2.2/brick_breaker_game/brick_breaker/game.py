"""Game orchestration module for the brick breaker game."""

from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    handle_wall_collision,
    handle_bricks_collision,
    handle_paddle_collision,
    check_paddle_collision
)
from .score import Score


class Game:
    """Orchestrates the game lifecycle and manages game entities."""

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0) -> None:
        """Initialize the game with default screen size and entities.

        Args:
            screen_width: The width of the game screen.
            screen_height: The height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(400.0, 300.0, 5.0, 5.0)
        self.paddle = Paddle(360.0, 550.0, 80.0, 10.0)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (screen_width - (10 * brick_width + 9 * brick_padding)) / 2
        start_y = 50.0
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        self.score = Score()

    def run(self) -> None:
        """Run the main game loop."""
        # In a full implementation, this would contain the pygame event loop
        # For this exercise, we'll just simulate a basic game flow
        
        # Move ball
        self.ball.move()
        
        # Handle collisions
        handle_wall_collision(self.ball, self.screen_width, self.screen_height)
        
        # Check if ball hits paddle
        handle_paddle_collision(self.ball, self.paddle)
        
        # Check if ball hits bricks
        handle_bricks_collision(self.ball, self.bricks)
        
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Update score based on destroyed bricks
        bricks_destroyed = sum(1 for brick in self.bricks if not brick.is_alive)
        self.score.update(bricks_destroyed)
        
        # Check win condition
        if self.score.is_win(sum(1 for brick in self.bricks if brick.is_alive)):
            print("Congratulations! You've won!")