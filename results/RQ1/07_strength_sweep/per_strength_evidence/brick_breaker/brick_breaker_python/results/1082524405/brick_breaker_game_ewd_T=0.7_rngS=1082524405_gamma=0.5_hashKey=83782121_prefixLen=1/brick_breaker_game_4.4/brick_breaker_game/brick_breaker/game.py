"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializing all game components
and coordinating their interactions during gameplay.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """Manages the overall game state and lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game components
        self.ball = Ball(400, 300, 5, 5)
        self.paddle = Paddle(350, 550, 100, 10)
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        self.score = Score()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the primary game loop, updating game state
        and rendering (in a full implementation).
        """
        # In a full implementation, this would contain the main game loop
        # with event handling, updates, and rendering
        pass

    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles:
        - Ball movement
        - Collision detection
        - Brick destruction
        - Score updates
        """
        # Move the ball
        self.ball.move()
        
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_collision(self.ball, self.paddle)
        
        # Check collision with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if brick.alive and check_collision(self.ball, brick):
                handle_ball_collision(self.ball, brick)
                brick.destroy()
                self.score.update(10)
        
        # Check if all bricks are destroyed
        destroyed_bricks = sum(1 for brick in self.bricks if not brick.alive)
        if self.score.is_win(len(self.bricks), destroyed_bricks):
            # In a full implementation, this would trigger a win condition
            pass

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        
        This method reinitializes all game components to their starting values.
        """
        # Reinitialize the ball
        self.ball = Ball(400, 300, 5, 5)
        
        # Reinitialize the paddle
        self.paddle = Paddle(350, 550, 100, 10)
        
        # Reinitialize bricks
        self.bricks.clear()
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Reset score
        self.score = Score()