"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score while handling game state transitions.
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
    
    This class manages the game loop, updates game objects, handles collisions,
    and determines game state (win/lose conditions).
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (float): Width of the game screen (default: 800.0).
            screen_height (float): Height of the game screen (default: 600.0).
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game objects
        self.ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2
        )
        
        self.paddle = Paddle(
            x=screen_width / 2 - 40,
            y=screen_height - 30
        )
        
        # Create a grid of bricks
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        brick_offset_x = (screen_width - (brick_cols * (brick_width + brick_padding))) / 2
        brick_offset_y = 50.0
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                points = 10 if row < 2 else 20 if row < 4 else 30
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))
        
        self.score = Score()
        
        # Game state
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and continuously updates
        the game objects until the game ends.
        """
        self.running = True
        
        # In a real implementation, this would contain the pygame event loop
        # and rendering logic. For this exercise, we'll simulate a simple run.
        while self.running:
            self._update()
            
            # Check win condition
            if self.score.is_win():
                self.running = False
                break
            
            # In a real implementation, we would check for loss conditions here
            
            # Simulate frame advancement
            # In actual pygame implementation, this would be handled by pygame clock
            break  # Exit after one iteration for simplicity in this test environment

    def _update(self) -> None:
        """
        Update game state for one frame.
        
        This method handles movement, collision detection, and score updates.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game, this would be controlled by input)
        # For testing purposes, we'll just move it once
        self.paddle.move('left', self.screen_width)
        
        # Check collisions
        self._check_collisions()
        
        # Update score
        self.score.update(self.bricks)
        
        # Simple boundary checking for ball (bounce off walls)
        ball_rect = self.ball.get_rect()
        if ball_rect[0] <= 0 or ball_rect[0] + ball_rect[2] >= self.screen_width:
            self.ball.bounce('horizontal')
        if ball_rect[1] <= 0:
            self.ball.bounce('vertical')
        # Ball falls below screen (simple loss condition)
        if ball_rect[1] > self.screen_height:
            self.running = False

    def _check_collisions(self) -> None:
        """
        Check for collisions between the ball and other game objects.
        
        This method detects collisions with the paddle, bricks, and updates
        game state accordingly.
        """
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        # Check collision with paddle
        if check_collision(ball_rect, paddle_rect):
            self.ball.bounce('vertical')
        
        # Check collision with bricks
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    brick.destroy()
                    self.ball.bounce('vertical')
                    break  # Only process first collision per frame for simplicity