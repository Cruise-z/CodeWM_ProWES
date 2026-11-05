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
    and determines game state (win/loss).
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width (float): Width of the game screen (default: 800.0).
            screen_height (float): Height of the game screen (default: 600.0).
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game objects
        self.ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2,
            radius=10.0,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        self.paddle = Paddle(
            x=screen_width / 2 - 40.0,
            y=screen_height - 30.0,
            width=80.0,
            height=10.0,
            speed=8.0
        )
        
        # Create bricks - 8 rows of 10 bricks
        self.bricks: List[Brick] = []
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (screen_width - (10 * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        for row in range(8):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Assign different point values to rows
                points = 10 + (7 - row) * 5  # Higher rows give more points
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))
        
        self.score = Score()
        
        # Game state
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and enters the main loop
        where game objects are updated, collisions are checked, and
        the game continues until it ends.
        """
        self.running = True
        while self.running:
            self._update()
            self._check_collisions()
            self._update_score()
            
            # Check win condition
            if self.score.is_win():
                self.running = False

    def _update(self) -> None:
        """
        Update all game objects positions.
        
        Moves the ball and updates the game state for the next frame.
        """
        self.ball.move()
        # In a real implementation, we would handle paddle movement here
        # For now, we'll leave it as a placeholder

    def _check_collisions(self) -> None:
        """
        Check for collisions between game objects.
        
        Handles collisions between the ball and walls, paddle, and bricks.
        """
        # Wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Paddle collision
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        if check_collision(ball_rect, paddle_rect):
            self.ball.bounce('vertical')
        
        # Brick collisions
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    self.ball.bounce('vertical')
                    brick.destroy()
                    break  # Only handle one collision per frame for simplicity

    def _update_score(self) -> None:
        """
        Update the score based on destroyed bricks.
        
        Calls the score manager to update points and track progress.
        """
        self.score.update(self.bricks)