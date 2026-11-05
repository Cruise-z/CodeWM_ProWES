"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create the complete gameplay experience.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game state, including the ball, paddle,
    bricks, and score. It controls the main game loop and handles
    the interactions between game entities.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: The width of the game screen (default: 800.0).
            screen_height: The height of the game screen (default: 600.0).
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(
            screen_width / 2 - 50.0,
            screen_height - 30.0
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (screen_width - (brick_cols * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method starts the game loop and continues until the game
        is explicitly stopped or the player loses.
        """
        self.running = True
        
        while self.running:
            self._update()
            self._handle_collisions()
            
            # Check win condition
            if not any(brick.alive for brick in self.bricks):
                break
            
            # Check lose condition (ball falls below paddle)
            if self.ball.y > self.screen_height:
                break

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method updates positions of game entities and handles
        boundary checks.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game this would be controlled by input)
        # For this implementation, we'll just keep it centered
        self.paddle.x = self.ball.x - self.paddle.width / 2
        self.paddle.keep_in_bounds(self.screen_width)

    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        
        This method checks for collisions between the ball and other
        game entities, and applies appropriate responses.
        """
        # Check collision with walls (left/right)
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        
        # Check collision with ceiling
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
        
        # Check collision with bricks
        for brick in self.bricks:
            if brick.alive and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce(vertical=True)
                self.score.update(10)
                break  # Only handle one collision per frame