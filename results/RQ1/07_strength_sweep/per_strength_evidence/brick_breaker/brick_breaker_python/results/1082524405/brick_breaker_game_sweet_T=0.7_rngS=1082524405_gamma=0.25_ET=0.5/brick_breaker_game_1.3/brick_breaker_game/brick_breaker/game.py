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
        brick_rows = 5
        brick_cols = 10
        brick_width = 50
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 30
        brick_offset_y = 50
        
        # Set total bricks for scoring
        self.score.set_total_bricks(brick_rows * brick_cols)
        
        # Create bricks in a grid pattern
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method orchestrates the game lifecycle, updating positions,
        checking collisions, and managing game state until the game ends.
        """
        # Simple game loop - in a real implementation this would be more complex
        # and likely involve pygame for actual rendering and input handling
        while not self._is_game_over():
            self._update_game_state()
            
    def _update_game_state(self) -> None:
        """Update the game state for one frame."""
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game this would respond to input)
        # For testing purposes, we'll just move it a bit
        self.paddle.move(0)  # No movement for now
        
        # Check collisions
        self._handle_collisions()
        
        # Check if ball is out of bounds (simple loss condition)
        if self.ball.y > 600:  # Screen height assumed to be 600
            # In a real game, this would trigger a life loss or game over
            pass
            
    def _handle_collisions(self) -> None:
        """Handle all collisions in the game."""
        # Ball-paddle collision
        if check_collision(self.ball, self.paddle):
            # Bounce the ball vertically when hitting the paddle
            self.ball.bounce(vertical=True)
            
        # Ball-brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                brick.destroy()
                self.score.update(brick.points)
                # Bounce the ball in the appropriate direction
                self.ball.bounce(vertical=True)
                
    def _is_game_over(self) -> bool:
        """
        Check if the game is over (win or lose).
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self.score.is_win() or self.score.is_loss()