"""
Game lifecycle orchestration for the Brick Breaker game.

This module defines the Game class which orchestrates the game's lifecycle,
managing the ball, paddle, bricks, and score.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """Orchestrates the Brick Breaker game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 40, screen_height - 30)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.lives = 3
        self.game_over = False
        self.won = False

    def run(self) -> str:
        """
        Run the main game loop.

        Returns:
            String indicating the game result ("win" or "lose")
        """
        # Start with some initial velocity
        self.ball.dx = 3.0
        self.ball.dy = -3.0
        
        while not self.game_over:
            # Handle input (simplified for this implementation)
            # In a real implementation, this would involve pygame events
            
            # Move the ball
            self.ball.move()
            
            # Move the paddle (simplified - always centered)
            self.paddle.x = self.screen_width // 2 - 40
            
            # Check collisions
            self._check_collisions()
            
            # Check win condition
            if self.score.is_win(
                sum(1 for brick in self.bricks if not brick.alive),
                len(self.bricks)
            ):
                self.won = True
                self.game_over = True
                
            # Check lose condition
            if self.ball.y > self.screen_height:
                self.lives -= 1
                if self.lives <= 0:
                    self.game_over = True
                else:
                    # Reset ball position
                    self.ball.x = self.screen_width // 2
                    self.ball.y = self.screen_height // 2
                    self.ball.dx = 3.0
                    self.ball.dy = -3.0
                    
        return "win" if self.won else "lose"

    def _check_collisions(self) -> None:
        """Check and handle collisions between game entities."""
        # Ball-paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_collision(self.ball, self.paddle)
            
        # Ball-brick collisions
        for brick in self.bricks:
            if brick.alive and check_collision(self.ball, brick):
                brick.destroy()
                handle_ball_collision(self.ball, brick)
                self.score.update(10)
                
                # Break early to avoid multiple collisions in one frame
                break