"""Game orchestration module for the brick breaker game."""

from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .score import Score
from .collision import check_collision


class Game:
    """Orchestrates the game lifecycle and manages game entities."""

    def __init__(self) -> None:
        """Initialize the game with all required components."""
        # Initialize game entities
        self.ball: Ball = Ball(400, 300, 5, 5)
        self.paddle: Paddle = Paddle(350, 550, 100, 20)
        
        # Create bricks - simple grid layout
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
                # Alternate colors for visual distinction
                health = 1 if row < 3 else 2
                self.bricks.append(Brick(x, y, brick_width, brick_height, health))
        
        self.score: Score = Score()

    def run(self) -> None:
        """Run the main game loop."""
        # This is a simplified implementation for the protocol test
        # In a full implementation, this would contain the pygame event loop
        pass

    def update(self) -> None:
        """Update game state including ball movement and collision detection."""
        # Move the ball
        self.ball.move()
        
        # Check collisions
        # Ball with walls (simple boundary checking)
        if self.ball.x <= 0 or self.ball.x >= 800:
            self.ball.bounce(horizontal=True)
        if self.ball.y <= 0:
            self.ball.bounce(vertical=True)
        
        # Ball with paddle
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
        
        # Ball with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow modification
            if check_collision(self.ball, brick) and brick.alive:
                self.ball.bounce(vertical=True)
                brick.destroy()
                self.score.update(10)
                break  # Only handle first collision per frame
        
        # Check if ball is out of bounds (bottom of screen)
        if self.ball.y > 600:
            # Reset ball position for simplicity
            self.ball.x = 400
            self.ball.y = 300
            self.ball.dx = 5
            self.ball.dy = 5