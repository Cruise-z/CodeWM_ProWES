"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the ball, paddle,
bricks, and score objects while handling the main game loop.
"""

from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision
from brick_breaker.score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game.

    This class manages the game state, updates game entities, and
    handles the game loop logic including collisions and scoring.
    """

    def __init__(self, width: float = 800.0, height: float = 600.0):
        """
        Initialize the game with default dimensions and entities.

        Args:
            width (float): The width of the game window. Defaults to 800.0.
            height (float): The height of the game window. Defaults to 600.0.
        """
        self._width = width
        self._height = height
        
        # Initialize game entities
        self._ball = Ball(x=width / 2, y=height / 2, radius=10.0)
        self._paddle = Paddle(
            x=width / 2 - 50.0,
            y=height - 50.0,
            width=100.0,
            height=10.0
        )
        
        # Create bricks in a grid pattern
        self._bricks: List[Brick] = []
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50.0
                brick = Brick(x=x, y=y, width=brick_width, height=brick_height)
                self._bricks.append(brick)
        
        # Initialize score tracking
        self._score = Score()
        self._score.set_total_bricks(len(self._bricks))
        
        # Game state flags
        self._game_over = False
        self._win = False

    @property
    def width(self) -> float:
        """Get the width of the game window."""
        return self._width

    @property
    def height(self) -> float:
        """Get the height of the game window."""
        return self._height

    @property
    def ball(self) -> Ball:
        """Get the game ball."""
        return self._ball

    @property
    def paddle(self) -> Paddle:
        """Get the game paddle."""
        return self._paddle

    @property
    def bricks(self) -> List[Brick]:
        """Get the list of bricks in the game."""
        return self._bricks

    @property
    def score(self) -> Score:
        """Get the game score tracker."""
        return self._score

    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.

        Checks for collisions between the ball and various game elements,
        updating positions and states accordingly.
        """
        # Ball collision with walls
        if self._ball.x - self._ball.radius <= 0 or self._ball.x + self._ball.radius >= self._width:
            self._ball.bounce('horizontal')
        if self._ball.y - self._ball.radius <= 0:
            self._ball.bounce('vertical')

        # Ball collision with paddle
        paddle_rect = self._paddle.get_rect()
        ball_rect = (self._ball.x - self._ball.radius, 
                    self._ball.y - self._ball.radius,
                    self._ball.radius * 2, 
                    self._ball.radius * 2)
        
        if check_collision(ball_rect, paddle_rect):
            self._ball.bounce('vertical')

        # Ball collision with bricks
        for brick in self._bricks:
            if not brick.is_destroyed:
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    brick.destroy()
                    self._score.update(brick.points)
                    self._ball.bounce('vertical')
                    break  # Only process one collision per frame

    def _update_game_state(self) -> None:
        """
        Update the game state based on current conditions.

        Checks for win/lose conditions and updates game flags.
        """
        # Check win condition
        if self._score.is_win():
            self._win = True
            self._game_over = True
            
        # Check lose condition (placeholder - could be ball falling off screen)
        if self._score.is_loss():
            self._game_over = True

    def run(self) -> None:
        """
        Run the main game loop.

        This method continuously updates the game state, handles input,
        and renders the game until the game ends.
        """
        # Simple game loop - in a real implementation, this would integrate
        # with pygame or similar framework for actual rendering and input
        while not self._game_over:
            # Update ball position
            self._ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Update game state
            self._update_game_state()
            
            # In a real implementation, this would handle input and rendering
            # For now, just simulate a small delay to prevent excessive looping
            pass