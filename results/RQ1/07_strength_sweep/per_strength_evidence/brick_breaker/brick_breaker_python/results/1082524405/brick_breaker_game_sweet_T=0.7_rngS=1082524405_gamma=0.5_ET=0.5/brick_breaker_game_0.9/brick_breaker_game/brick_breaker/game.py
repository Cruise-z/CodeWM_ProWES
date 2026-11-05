"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state and flow.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game.
    
    This class manages the game loop, updates game entities, and 
    handles the game state transitions.
    """

    def __init__(self, width: int = 800, height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            width: Screen width (default: 800)
            height: Screen height (default: 600)
        """
        self.width = width
        self.height = height
        
        # Initialize game entities
        self.ball = Ball(width // 2, height // 2)
        self.paddle = Paddle(width // 2, height - 50)
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        brick_width = 60.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        start_x = (self.width - (cols * (brick_width + brick_padding) - brick_padding)) / 2
        start_y = 50.0
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def _handle_collisions(self) -> None:
        """Handle all collisions in the game."""
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_collision(self.ball, self.paddle)
            
        # Check collision with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if check_collision(self.ball, brick):
                handle_ball_collision(self.ball, brick)
                brick.destroy()
                self.score.update(10)  # Add points for destroying a brick
                break  # Only handle one collision per frame

    def _update_game_state(self) -> None:
        """Update the game state including positions and collisions."""
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Check if ball went below the screen (game over condition)
        if self.ball.y > self.height:
            self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method starts the game loop and continues until the game ends.
        """
        self.running = True
        
        while self.running:
            # Update game state
            self._update_game_state()
            
            # Check win condition
            if self.score.is_win(len(self.bricks)):
                self.running = False
                
        # Game ended - could show final score or restart option here
        print(f"Game Over! Final Score: {self.score.value}")