"""
Game lifecycle orchestration for the brick breaker game.

This module defines the main Game class which orchestrates the game lifecycle,
managing the ball, paddle, bricks, and score.
"""

from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .score import Score
from .collision import check_collision


class Game:
    """Orchestrates the brick breaker game lifecycle."""

    def __init__(self) -> None:
        """Initialize a new Game instance."""
        # Initialize game entities
        self.ball = Ball(400, 300, 5, 5)
        self.paddle = Paddle(350, 550, 100, 20)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick parameters
        brick_width = 75
        brick_height = 20
        brick_rows = 5
        brick_cols = 10
        brick_padding = 5
        brick_offset_x = 30
        brick_offset_y = 60
        
        # Create bricks in a grid pattern
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                # Alternate brick health for visual distinction
                health = 1 if row < 3 else 2
                self.bricks.append(Brick(x, y, brick_width, brick_height, health))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method orchestrates the game lifecycle by updating game state
        and handling collisions. It continues running until the game ends.
        """
        # Game loop would typically run here
        # For this implementation, we'll just simulate a basic game flow
        pass

    def update(self) -> None:
        """
        Update the game state.
        
        This method updates the positions of game entities and checks for
        collisions. It also handles brick destruction and score updates.
        """
        # Move the ball
        self.ball.move()
        
        # Check for collisions with walls
        # Right wall
        if self.ball.x + self.ball.radius > 800:
            self.ball.bounce(horizontal=True)
        # Left wall
        if self.ball.x - self.ball.radius < 0:
            self.ball.bounce(horizontal=True)
        # Top wall
        if self.ball.y - self.ball.radius < 0:
            self.ball.bounce(vertical=True)
        
        # Check for collision with paddle
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
        
        # Check for collision with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to safely remove items
            if check_collision(self.ball, brick):
                self.ball.bounce(vertical=True)
                brick.destroy()
                if not brick.is_alive:
                    self.bricks.remove(brick)
                    self.score.update(10)  # Award points for destroying a brick
                break
        
        # Check if ball is out of bounds (bottom of screen)
        if self.ball.y > 600:
            # Game over condition - reset ball position
            self.ball.x = 400
            self.ball.y = 300
            self.ball.dx = 5
            self.ball.dy = 5