"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the ball, paddle,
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
    Main game class that orchestrates the Brick Breaker gameplay.

    This class manages the game state, including the ball, paddle, bricks,
    and score, and controls the main game loop.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default settings.

        Args:
            screen_width (float): Width of the game screen. Defaults to 800.0.
            screen_height (float): Height of the game screen. Defaults to 600.0.
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        
        # Initialize game entities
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
                brick = Brick(x, y, brick_width, brick_height, points=10)
                self._bricks.append(brick)
        
        # Initialize score tracking
        self._score = Score()
        
        # Game state flags
        self._game_over = False
        self._won = False

    @property
    def ball(self) -> Ball:
        """Get the game's ball instance."""
        return self._ball

    @property
    def paddle(self) -> Paddle:
        """Get the game's paddle instance."""
        return self._paddle

    @property
    def bricks(self) -> List[Brick]:
        """Get the list of bricks in the game."""
        return self._bricks

    @property
    def score(self) -> Score:
        """Get the game's score tracker."""
        return self._score

    def _handle_collisions(self) -> None:
        """
        Handle all collision events in the game.

        Checks for collisions between the ball and walls, paddle, and bricks,
        and responds appropriately by bouncing the ball or destroying bricks.
        """
        # Ball collision with walls
        if self._ball.x - self._ball.radius <= 0 or self._ball.x + self._ball.radius >= self._screen_width:
            self._ball.bounce('horizontal')
        
        if self._ball.y - self._ball.radius <= 0:
            self._ball.bounce('vertical')
        
        # Ball collision with paddle
        paddle_rect = self._paddle.get_rect()
        ball_rect = (self._ball.x - self._ball.radius, self._ball.y - self._ball.radius,
                    self._ball.radius * 2, self._ball.radius * 2)
        
        if check_collision(paddle_rect, ball_rect):
            self._ball.bounce('vertical')
        
        # Ball collision with bricks
        for brick in self._bricks:
            if not brick.is_destroyed:
                brick_rect = brick.get_rect()
                ball_rect = (self._ball.x - self._ball.radius, self._ball.y - self._ball.radius,
                            self._ball.radius * 2, self._ball.radius * 2)
                
                if check_collision(brick_rect, ball_rect):
                    brick.destroy()
                    self._ball.bounce('vertical')
                    break  # Only handle one collision per frame to prevent multiple brick destructions

    def _update_game_state(self) -> None:
        """
        Update the game state including score and win/loss conditions.

        This method updates the score based on destroyed bricks and checks
        if the player has won or lost the game.
        """
        # Update score
        self._score.update(self._bricks)
        
        # Check win condition
        if self._score.has_won(self._bricks):
            self._game_over = True
            self._won = True
        
        # Check loss condition (simplified - in a real game this might check for lives)
        # For now, we only consider winning as a game ending condition
        if self._ball.y > self._screen_height:
            self._game_over = True
            self._won = False

    def run(self) -> str:
        """
        Run the main game loop.

        Controls the game flow, updating positions, checking collisions,
        and determining game state until the game ends.

        Returns:
            str: A message indicating the outcome of the game.
        """
        # Simple game loop simulation
        # In a real pygame implementation, this would run continuously until game over
        self._ball.move()
        self._handle_collisions()
        self._update_game_state()
        
        # Return appropriate message based on game outcome
        if self._won:
            return "Congratulations! You won the game!"
        elif self._game_over:
            return "Game Over! Better luck next time."
        else:
            return "Game running..."

    def move_paddle(self, direction: str) -> None:
        """
        Move the paddle in the specified direction.

        Args:
            direction (str): Direction to move - 'left' or 'right'.
        """
        self._paddle.move(direction, self._screen_width)