"""Orchestration module for the brick breaker game."""

from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision, check_paddle_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """Main game class that orchestrates the game lifecycle."""

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0) -> None:
        """Initialize the game with default screen size and create game entities.

        Args:
            screen_width: The width of the game screen.
            screen_height: The height of the game screen.
        """
        self.screen_width: float = screen_width
        self.screen_height: float = screen_height
        
        # Initialize game entities
        self.ball: Ball = Ball(400.0, 300.0, 5.0, 5.0)
        self.paddle: Paddle = Paddle(360.0, 550.0, 80.0, 10.0)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (screen_width - (10 * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        self.score: Score = Score()
        self.lives: int = 3
        self.game_over: bool = False
        self.won: bool = False

    def run(self) -> None:
        """Run the main game loop."""
        while not self.game_over:
            self._update()
            self._check_collisions()
            self._check_game_state()

    def _update(self) -> None:
        """Update game state."""
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game this would be handled by input)
        # For simplicity in this test environment we'll just keep it still
        
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Check if ball is out of bounds (bottom of screen)
        if self.ball.y > self.screen_height:
            self._lose_life()

    def _check_collisions(self) -> None:
        """Check for collisions between game entities."""
        # Check ball-brick collisions
        for brick in self.bricks:
            if check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(10)
                break  # Only handle first collision per frame
        
        # Check ball-paddle collision
        if check_paddle_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)

    def _check_game_state(self) -> None:
        """Check win/loss conditions."""
        # Check win condition
        bricks_destroyed = sum(1 for brick in self.bricks if not brick.is_alive)
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            self.won = True
            self.game_over = True
        
        # Check loss condition
        if self.lives <= 0:
            self.game_over = True

    def _lose_life(self) -> None:
        """Handle losing a life."""
        self.lives -= 1
        # Reset ball position
        self.ball.x = self.screen_width / 2
        self.ball.y = self.screen_height / 2
        self.ball.dx = 5.0
        self.ball.dy = 5.0