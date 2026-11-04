"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializing game entities and
coordinating their interactions according to game rules.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import handle_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score, and controls the main game loop.
    """

    def __init__(self) -> None:
        """Initialize the game with default entities and state."""
        # Initialize game entities
        self.ball = Ball(400, 300)
        self.paddle = Paddle(350, 550)
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 30
        brick_offset_y = 60
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y))
        
        # Initialize score
        self.score = Score()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's primary execution flow,
        including input processing, updating game state, and rendering.
        """
        # Game loop variables
        running = True
        
        # Main game loop
        while running:
            # Process events (handle input, etc.)
            # In a full implementation, this would process pygame events
            
            # Update game state
            self._update()
            
            # Check for game over conditions
            if self.score.is_game_over(self.bricks):
                running = False
                break
            
            # Check for win condition
            if self.score.is_win(self.bricks):
                running = False
                break
        
        # Game ended, print final score
        print(f"Game Over! Final Score: {self.score.value}")

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles ball movement, collision detection,
        and updating the score.
        """
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        handle_collision(self.ball, self.paddle, self.bricks)
        
        # Update score based on bricks destroyed
        # Note: In a real implementation, this would be more sophisticated
        # For now, we'll just check if any bricks were destroyed and update score
        # This is a simplified version - in practice, bricks would provide points
        # when destroyed and score would be updated accordingly
        
        # Simple boundary checking for ball (bouncing off walls)
        if self.ball.x <= 0 or self.ball.x >= 800:
            self.ball.bounce(horizontal=True)
        if self.ball.y <= 0:
            self.ball.bounce(vertical=True)
            
        # Check if ball is out of bounds (player loses a life)
        if self.ball.y > 600:
            self.score.lose_life()
            # Reset ball position
            self.ball.x = 400
            self.ball.y = 300
            self.ball.dx = 5.0
            self.ball.dy = -5.0