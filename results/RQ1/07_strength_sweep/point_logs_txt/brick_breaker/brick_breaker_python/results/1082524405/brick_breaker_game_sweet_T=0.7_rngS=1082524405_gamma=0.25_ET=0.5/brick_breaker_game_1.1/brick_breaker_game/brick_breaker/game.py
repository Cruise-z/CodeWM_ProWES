"""
Game lifecycle orchestration for the Brick Breaker game.

This module defines the Game class which manages the overall game state,
coordinates the game entities, and controls the main game loop.
"""

from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """Orchestrates the Brick Breaker game lifecycle."""

    def __init__(self) -> None:
        """Initialize a new Game instance."""
        # Create game entities
        self.ball = Ball(400, 300)
        self.paddle = Paddle(350, 550)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Set initial ball velocity
        self.ball.velocity_x = 3.0
        self.ball.velocity_y = -3.0

    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the start of the game."""
        # Set up a grid of bricks
        brick_width = 50
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Set total bricks for scoring
        self.score.set_total_bricks(rows * cols)
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method orchestrates the game flow, including updating
        positions, checking collisions, and handling game events.
        """
        # Simple game loop for demonstration
        # In a real implementation, this would integrate with pygame
        for _ in range(100):  # Simulate 100 game steps
            # Move the ball
            self.ball.move()
            
            # Move the paddle (in a real game, this would be controlled by input)
            # For testing purposes, we'll just move it left and right
            self.paddle.move(-1)  # Move left
            
            # Check for collisions
            self._handle_collisions()
            
            # Check win condition
            if self.score.is_win():
                break

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Check ball-paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
        
        # Check ball-brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                brick.destroy()
                self.score.update(brick.points)
                self.ball.bounce(vertical=True)
                
        # Check wall collisions
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= 800:
            self.ball.bounce(horizontal=True)
            
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Bottom wall (lose condition)
        if self.ball.y + self.ball.radius >= 600:
            # In a real game, this would end the game
            pass