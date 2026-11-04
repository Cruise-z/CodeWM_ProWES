"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's lifecycle, managing the ball, paddle,
bricks, and score while handling the main game loop.
"""

from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision
from brick_breaker.score import Score


class Game:
    """
    Orchestrates the Brick Breaker game lifecycle.

    This class manages the game state, including the ball, paddle,
    bricks, and score, and controls the main game loop.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize a new Game instance.

        Args:
            screen_width (float): Width of the game screen. Defaults to 800.0.
            screen_height (float): Height of the game screen. Defaults to 600.0.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2,
            radius=10.0
        )
        
        self.paddle = Paddle(
            x=screen_width / 2 - 50,
            y=screen_height - 30,
            width=100.0,
            height=20.0
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """Create the initial set of bricks for the game."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        brick_offset_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) / 2
        brick_offset_y = 50.0
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                brick = Brick(x, y, brick_width, brick_height, points=10)
                self.bricks.append(brick)

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball and wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Ball and paddle collision
        paddle_rect = self.paddle.get_rect()
        ball_rect = (self.ball.x - self.ball.radius, self.ball.y - self.ball.radius,
                     self.ball.radius * 2, self.ball.radius * 2)
        
        if check_collision(paddle_rect, ball_rect):
            self.ball.bounce('vertical')
            
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(brick_rect, ball_rect):
                    brick.destroy()
                    self.ball.bounce('vertical')
                    self.score.add_points(brick.points)
                    break  # Only handle one collision per frame for simplicity

    def _check_game_end_conditions(self) -> None:
        """Check if the game should end based on win/lose conditions."""
        if self.score.is_game_over():
            self.running = False
        elif self.score.is_game_won():
            self.running = False

    def run(self) -> None:
        """
        Run the main game loop.

        This method initializes the game state and runs until the game ends.
        """
        self.running = True
        
        while self.running:
            # Handle collisions
            self._handle_collisions()
            
            # Move ball
            self.ball.move()
            
            # Check game end conditions
            self._check_game_end_conditions()
            
            # Update score (in case bricks were destroyed)
            self.score.update(self.bricks)
            
            # Simple game over condition: ball falls below screen
            if self.ball.y > self.screen_height:
                self.score.lose_life()
                if not self.score.is_game_over():
                    # Reset ball position
                    self.ball.x = self.screen_width / 2
                    self.ball.y = self.screen_height / 2
                    self.ball.speed_x = 5.0
                    self.ball.speed_y = 5.0
                else:
                    self.running = False