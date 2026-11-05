"""
Game lifecycle orchestration for the Brick Breaker game.

This module defines the Game class which coordinates the game's lifecycle,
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

    def __init__(self, ball_start_x: float = 400, ball_start_y: float = 300,
                 paddle_start_x: float = 360, paddle_start_y: float = 550,
                 brick_rows: int = 5, brick_cols: int = 10) -> None:
        """
        Initialize the game with default entities and settings.

        Args:
            ball_start_x: Initial x-coordinate of the ball
            ball_start_y: Initial y-coordinate of the ball
            paddle_start_x: Initial x-coordinate of the paddle
            paddle_start_y: Initial y-coordinate of the paddle
            brick_rows: Number of rows of bricks
            brick_cols: Number of columns of bricks
        """
        # Initialize game entities
        self.ball = Ball(ball_start_x, ball_start_y)
        self.paddle = Paddle(paddle_start_x, paddle_start_y)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create bricks
        self._create_bricks(brick_rows, brick_cols)
        
        # Game state
        self.lives: int = 3
        self.game_over: bool = False
        self.won: bool = False

    def _create_bricks(self, rows: int, cols: int) -> None:
        """
        Create a grid of bricks.

        Args:
            rows: Number of rows of bricks
            cols: Number of columns of bricks
        """
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = 50
        start_y = 50
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Check ball-paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_collision(self.ball, self.paddle)
            
        # Check ball-brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if brick.exists and check_collision(self.ball, brick):
                handle_ball_collision(self.ball, brick)
                brick.destroy()
                bricks_to_remove.append(brick)
                self.score.update(10)
                
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)

    def _check_game_end_conditions(self) -> None:
        """Check if the game has ended (win or lose)."""
        # Check win condition
        if len([b for b in self.bricks if b.exists]) == 0:
            self.won = True
            self.game_over = True
            
        # Check lose condition (ball falls below paddle)
        if self.ball.y > 600:  # Assuming screen height is 600
            self.lives -= 1
            if self.lives <= 0:
                self.game_over = True
            else:
                # Reset ball position
                self.ball.x = 400
                self.ball.y = 300
                self.ball.dx = 2.0
                self.ball.dy = -2.0

    def run(self) -> str:
        """
        Run the main game loop.

        Returns:
            String indicating the game result ('win' or 'lose')
        """
        # Main game loop
        while not self.game_over:
            # Move ball and paddle
            self.ball.move()
            self.paddle.move(0)  # No movement in this simplified version
            
            # Handle collisions
            self._handle_collisions()
            
            # Check game end conditions
            self._check_game_end_conditions()
            
        # Return result
        if self.won:
            return "win"
        else:
            return "lose"