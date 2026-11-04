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
        # In a real implementation, this would contain the main game loop
        # with event handling, rendering, and game state updates
        pass

    def update(self) -> None:
        """
        Update the game state.
        
        This method handles game logic updates including ball movement,
        collision detection, and score updates.
        """
        # Move the ball
        self.ball.move()
        
        # Check for collisions with walls
        self._handle_wall_collisions()
        
        # Check for collisions with paddle
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
        
        # Check for collisions with bricks
        self._handle_brick_collisions()
        
        # Check for game over condition (ball falls below paddle)
        if self.ball.y > 600:
            # Game over logic would go here
            pass

    def _handle_wall_collisions(self) -> None:
        """Handle collisions with the game boundaries."""
        # Left and right wall collisions
        if self.ball.x <= 0 or self.ball.x >= 800:
            self.ball.bounce(horizontal=True)
        
        # Top wall collision
        if self.ball.y <= 0:
            self.ball.bounce(vertical=True)

    def _handle_brick_collisions(self) -> None:
        """Handle collisions between the ball and bricks."""
        for brick in self.bricks[:]:  # Iterate over a copy to allow modification
            if check_collision(self.ball, brick):
                # Destroy the brick
                brick.destroy()
                
                # Remove destroyed bricks from the list
                if not brick.is_alive:
                    self.bricks.remove(brick)
                
                # Bounce the ball
                self.ball.bounce(vertical=True)
                
                # Update score
                self.score.update(10)
                break  # Only handle one collision per frame