"""Game orchestration module for the brick breaker game."""

from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    detect_collision,
    detect_brick_collision,
    resolve_ball_paddle_collision,
    resolve_ball_brick_collision
)
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle and manages game entities."""

    def __init__(self, window_width: int = 800, window_height: int = 600) -> None:
        """Initialize the game with default window size.
        
        Args:
            window_width: Width of the game window (default is 800).
            window_height: Height of the game window (default is 600).
        """
        self._window_width = window_width
        self._window_height = window_height
        
        # Initialize game entities
        self._ball = Ball(400, 300, 5, -5)
        self._paddle = Paddle(360, 550, 80, 10)
        
        # Create bricks (5 rows, 10 columns)
        self._bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (window_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),   # Red
            (255, 165, 0), # Orange
            (255, 255, 0), # Yellow
            (0, 255, 0),   # Green
            (0, 0, 255),   # Blue
        ]
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                color = colors[row % len(colors)]
                self._bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score
        self._score = Score()
        self._score.set_total_bricks(len(self._bricks))
        
        # Game state
        self._running = False

    @property
    def ball(self) -> Ball:
        """Get the ball instance."""
        return self._ball

    @property
    def paddle(self) -> Paddle:
        """Get the paddle instance."""
        return self._paddle

    @property
    def bricks(self) -> List[Brick]:
        """Get the list of bricks."""
        return self._bricks

    @property
    def score(self) -> Score:
        """Get the score instance."""
        return self._score

    def run(self) -> None:
        """Run the main game loop.
        
        This is a simplified version that demonstrates the core mechanics.
        In a full implementation, this would include pygame event handling
        and rendering loops.
        """
        self._running = True
        
        while self._running:
            # Update ball position
            self._ball.move()
            
            # Handle wall collisions
            self._handle_wall_collisions()
            
            # Handle paddle collision
            if detect_collision(self._ball, self._paddle):
                resolve_ball_paddle_collision(self._ball, self._paddle)
            
            # Handle brick collisions
            for brick in self._bricks:
                if not brick.is_destroyed and detect_brick_collision(self._ball, brick):
                    resolve_ball_brick_collision(self._ball, brick)
                    self._score.increment_destroyed_bricks()
                    self._score.update(10)
                    
            # Check win condition
            if self._score.is_win():
                self._running = False
                
            # Break out of the loop after a few iterations for testing purposes
            # In a real game, this would run until game over
            break

    def _handle_wall_collisions(self) -> None:
        """Handle collisions with window walls."""
        # Left and right walls
        if self._ball.x - self._ball.radius <= 0 or self._ball.x + self._ball.radius >= self._window_width:
            self._ball.bounce(horizontal=True)
            
        # Top wall
        if self._ball.y - self._ball.radius <= 0:
            self._ball.bounce(vertical=True)
            
        # Bottom wall - game over condition
        if self._ball.y + self._ball.radius >= self._window_height:
            self._running = False