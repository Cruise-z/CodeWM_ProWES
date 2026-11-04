"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the movement of
entities and handling game state transitions.
"""

from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    check_brick_collision,
    handle_wall_collision,
    handle_paddle_collision,
    handle_brick_collision
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game state, including the ball, paddle,
    bricks, and score. It controls the main game loop and handles
    interactions between game entities.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(x=screen_width // 2, y=screen_height // 2)
        self.paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 30
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """Create the initial set of bricks."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method continuously updates the game state until the game ends.
        """
        self.running = True
        
        while self.running:
            # Handle events (placeholder for pygame event handling)
            # In a full implementation, this would process keyboard/mouse input
            
            # Update game state
            self._update()
            
            # Check win condition
            if self._check_win():
                print("Congratulations! You won!")
                break
            
            # Check loss condition (ball falls below paddle)
            if self.ball.y > self.screen_height:
                print("Game Over! You lost.")
                break

    def _update(self) -> None:
        """Update the game state for one frame."""
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        handle_wall_collision(self.ball, self.screen_width, self.screen_height)
        handle_paddle_collision(self.ball, self.paddle)
        
        # Check brick collisions
        for brick in self.bricks:
            if brick.alive:
                handle_brick_collision(self.ball, brick)
                if not brick.alive:
                    self.score.update(10)

    def _check_win(self) -> bool:
        """
        Check if all bricks have been destroyed.
        
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        for brick in self.bricks:
            if brick.alive:
                return False
        return True

    def move_paddle(self, direction: str) -> None:
        """
        Move the paddle in the specified direction.
        
        Args:
            direction: Direction to move ('left' or 'right')
        """
        self.paddle.move(direction)