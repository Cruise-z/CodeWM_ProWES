"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score while handling game state transitions.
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

    This class manages the game state, updates game objects, and handles
    the main game loop including collision detection and scoring.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize a new Game instance.

        Args:
            screen_width (float): Width of the game screen. Defaults to 800.0.
            screen_height (float): Height of the game screen. Defaults to 600.0.
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        
        # Initialize game objects
        self._ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2,
            radius=10.0
        )
        
        self._paddle = Paddle(
            x=screen_width / 2 - 50,
            y=screen_height - 50,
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
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x, y, brick_width, brick_height)
                self._bricks.append(brick)
        
        self._score = Score()
        
        # Game state
        self._game_over = False
        self._won = False

    @property
    def ball(self) -> Ball:
        """Get the game's ball object."""
        return self._ball

    @property
    def paddle(self) -> Paddle:
        """Get the game's paddle object."""
        return self._paddle

    @property
    def bricks(self) -> List[Brick]:
        """Get the list of bricks in the game."""
        return self._bricks

    @property
    def score(self) -> Score:
        """Get the game's score object."""
        return self._score

    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.

        Checks collisions between the ball and walls, paddle, and bricks.
        """
        # Wall collisions
        if self._ball.x - self._ball.radius <= 0 or self._ball.x + self._ball.radius >= self._screen_width:
            self._ball.bounce('horizontal')
        
        if self._ball.y - self._ball.radius <= 0:
            self._ball.bounce('vertical')
        
        # Paddle collision
        paddle_rect = self._paddle.get_rect()
        ball_rect = (self._ball.x - self._ball.radius, 
                    self._ball.y - self._ball.radius, 
                    self._ball.radius * 2, 
                    self._ball.radius * 2)
        
        if check_collision(paddle_rect, ball_rect):
            self._ball.bounce('vertical')
        
        # Brick collisions
        for brick in self._bricks:
            if brick.is_destroyed:
                continue
                
            brick_rect = brick.get_rect()
            ball_rect = (self._ball.x - self._ball.radius, 
                        self._ball.y - self._ball.radius, 
                        self._ball.radius * 2, 
                        self._ball.radius * 2)
            
            if check_collision(brick_rect, ball_rect):
                self._ball.bounce('vertical')
                brick.destroy()
                break  # Only handle one collision per frame

    def _update_game_state(self) -> None:
        """
        Update the game state including score and win/loss conditions.
        """
        # Update score based on destroyed bricks
        self._score.update(self._bricks)
        
        # Check win condition
        if self._score.has_won(self._bricks):
            self._won = True
            self._game_over = True
        
        # Check loss condition (placeholder - could be ball falling off screen)
        if self._score.has_lost(self._bricks):
            self._game_over = True

    def run(self) -> None:
        """
        Run the main game loop.

        Continues updating game objects and handling events until the game ends.
        """
        # Simple game loop simulation
        # In a real implementation, this would integrate with pygame
        while not self._game_over:
            # Move the ball
            self._ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Update game state
            self._update_game_state()
            
            # Break after a few iterations for demonstration
            # In a real game, this would run continuously until game over
            break