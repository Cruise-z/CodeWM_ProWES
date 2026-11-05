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
    Main game class that orchestrates the Brick Breaker gameplay.

    This class manages the game state, updates game entities, and handles
    game logic including collisions, scoring, and win/loss conditions.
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
            x=screen_width / 2 - 50.0,
            y=screen_height - 50.0,
            width=100.0,
            height=10.0
        )
        
        # Create bricks - 10 rows of 8 bricks
        self._bricks: List[Brick] = []
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (screen_width - (8 * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Different colors for different rows (simplified)
                points = 10 + (9 - row) * 5  # Higher points for lower rows
                self._bricks.append(Brick(x, y, brick_width, brick_height, points))
        
        # Initialize score tracking
        self._score = Score()
        self._score.set_total_bricks(len(self._bricks))
        
        # Game state flags
        self._game_running = True
        self._game_won = False
        self._game_lost = False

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
        """Get the list of game bricks."""
        return self._bricks

    @property
    def score(self) -> Score:
        """Get the game score tracker."""
        return self._score

    def run(self) -> str:
        """
        Run the main game loop.

        Returns:
            str: A message indicating the game result.
        """
        # In a real implementation, this would contain the pygame game loop
        # For now, we'll simulate a basic execution flow
        self._update_game_state()
        return self._get_game_result()

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.

        Handles ball movement, collision detection, and game logic.
        """
        # Move the ball
        self._ball.move()
        
        # Handle wall collisions
        self._handle_wall_collisions()
        
        # Handle paddle collision
        self._handle_paddle_collision()
        
        # Handle brick collisions
        self._handle_brick_collisions()
        
        # Check win condition
        self._check_win_condition()
        
        # Check loss condition (ball falls below paddle)
        self._check_loss_condition()

    def _handle_wall_collisions(self) -> None:
        """Handle collisions with screen walls."""
        # Left and right walls
        if self._ball.x - self._ball.radius <= 0 or self._ball.x + self._ball.radius >= self._screen_width:
            self._ball.bounce('horizontal')
        
        # Top wall
        if self._ball.y - self._ball.radius <= 0:
            self._ball.bounce('vertical')
        
        # Bottom wall (loss condition)
        if self._ball.y + self._ball.radius >= self._screen_height:
            self._game_lost = True

    def _handle_paddle_collision(self) -> None:
        """Handle collision between ball and paddle."""
        paddle_rect = self._paddle.get_rect()
        ball_rect = (self._ball.x - self._ball.radius, 
                    self._ball.y - self._ball.radius, 
                    self._ball.radius * 2, 
                    self._ball.radius * 2)
        
        if check_collision(paddle_rect, ball_rect):
            self._ball.bounce('vertical')

    def _handle_brick_collisions(self) -> None:
        """Handle collisions between ball and bricks."""
        # Create a copy of bricks to avoid modification during iteration
        bricks_to_check = [brick for brick in self._bricks if not brick.is_destroyed]
        
        for brick in bricks_to_check:
            brick_rect = brick.get_rect()
            ball_rect = (self._ball.x - self._ball.radius, 
                        self._ball.y - self._ball.radius, 
                        self._ball.radius * 2, 
                        self._ball.radius * 2)
            
            if check_collision(brick_rect, ball_rect):
                brick.destroy()
                self._score.update(brick.points)
                self._ball.bounce('vertical')
                break  # Only handle one collision per frame for simplicity

    def _check_win_condition(self) -> None:
        """Check if all bricks have been destroyed."""
        if self._score.is_win():
            self._game_won = True

    def _check_loss_condition(self) -> None:
        """Check if the ball has fallen below the paddle."""
        if self._ball.y > self._screen_height:
            self._game_lost = True

    def _get_game_result(self) -> str:
        """
        Determine the final game result.

        Returns:
            str: A message describing the game outcome.
        """
        if self._game_won:
            return f"Congratulations! You won with a score of {self._score.current_score}"
        elif self._game_lost:
            return f"Game Over! You lost with a score of {self._score.current_score}"
        else:
            return "Game in progress"

    def move_paddle(self, direction: str) -> None:
        """
        Move the paddle in the specified direction.

        Args:
            direction (str): Direction to move - 'left' or 'right'.
        """
        self._paddle.move(direction, self._screen_width)