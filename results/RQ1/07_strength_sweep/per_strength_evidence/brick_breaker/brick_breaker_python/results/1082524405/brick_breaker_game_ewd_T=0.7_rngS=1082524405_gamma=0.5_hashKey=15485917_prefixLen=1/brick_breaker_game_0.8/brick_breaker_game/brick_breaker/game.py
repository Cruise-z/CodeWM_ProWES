"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the ball, paddle,
bricks, and score systems to create a complete game experience.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, updates game objects, and handles
    the game loop logic including collision detection and scoring.
    """

    def __init__(self, width: int = 800, height: int = 600):
        """
        Initialize a new Game instance.
        
        Args:
            width: Screen width in pixels (default: 800)
            height: Screen height in pixels (default: 600)
        """
        self.width = width
        self.height = height
        
        # Initialize game objects
        self.ball = Ball(x=width / 2, y=height / 2)
        self.paddle = Paddle(
            x=width / 2 - 50,
            y=height - 50,
            width=100,
            height=15,
            speed=8.0
        )
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Set paddle bounds
        self.paddle.set_bounds(0, width - self.paddle.width)
        
        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_width = 80
        brick_height = 30
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Start position for the first brick
        start_x = (self.width - (cols * (brick_width + brick_padding))) / 2
        start_y = 50
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Different point values for different rows
                points = 10 + (rows - row - 1) * 5
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball-wall collisions
        ball_rect = self.ball.get_rect()
        
        # Left and right wall collisions
        if ball_rect[0] <= 0 or ball_rect[0] + ball_rect[2] >= self.width:
            self.ball.bounce(horizontal=True)
            
        # Top wall collision
        if ball_rect[1] <= 0:
            self.ball.bounce(vertical=True)
            
        # Bottom wall collision (lose condition)
        if ball_rect[1] + ball_rect[3] >= self.height:
            self.score.set_game_over(True)
            return
            
        # Ball-paddle collision
        paddle_rect = self.paddle.get_rect()
        if check_collision(ball_rect, paddle_rect):
            self.ball.bounce(vertical=True)
            # Add some angle based on where the ball hits the paddle
            ball_center = ball_rect[0] + ball_rect[2] / 2
            paddle_center = paddle_rect[0] + paddle_rect[2] / 2
            offset = (ball_center - paddle_center) / (paddle_rect[2] / 2)
            self.ball.speed_x = 5 * offset
            
        # Ball-brick collisions
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    brick.destroy()
                    self.ball.bounce(vertical=True)
                    self.score.update(brick.points)
                    # Check win condition after destroying a brick
                    if self.score.check_win_condition(self.bricks):
                        self.score.set_win(True)
                        self.score.set_game_over(True)
                    break  # Only handle one collision per frame

    def _update_game_objects(self) -> None:
        """Update all game objects positions and states."""
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game this would be controlled by input)
        # For now we'll just move it in a simple pattern
        self.paddle.move(1)  # Move right
        self.paddle.constrain_to_bounds()
        
        # Handle collisions
        self._handle_collisions()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method continuously updates the game state and handles
        game events until the game ends.
        """
        # In a real implementation, this would contain a pygame event loop
        # For this simplified version, we'll just simulate a few updates
        for _ in range(100):  # Simulate 100 frames
            self._update_game_objects()
            if self.score.is_game_over():
                break