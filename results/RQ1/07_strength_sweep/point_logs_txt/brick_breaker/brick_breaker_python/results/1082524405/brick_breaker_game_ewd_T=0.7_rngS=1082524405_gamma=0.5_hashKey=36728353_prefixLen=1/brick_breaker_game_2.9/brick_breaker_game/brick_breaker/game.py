"""Game orchestration module for the brick breaker game."""

from typing import List
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.score import Score
from brick_breaker.collision import (
    detect_collision,
    detect_brick_collision,
    resolve_ball_paddle_collision,
    resolve_ball_brick_collision
)


class Game:
    """Orchestrates the game lifecycle and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default screen size and entities.
        
        Args:
            screen_width: Width of the game screen (default is 800).
            screen_height: Height of the game screen (default is 600).
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        
        # Initialize game entities
        self._ball = Ball(400, 300, 5, -5)
        self._paddle = Paddle(360, 550, 80, 10)
        
        # Create bricks (5 rows, 10 columns)
        self._bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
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
        
        # Initialize score tracking
        self._score = Score()
        
        # Game state
        self._game_running = False

    @property
    def ball(self) -> Ball:
        """Get the ball entity."""
        return self._ball

    @property
    def paddle(self) -> Paddle:
        """Get the paddle entity."""
        return self._paddle

    @property
    def bricks(self) -> List[Brick]:
        """Get the list of bricks."""
        return self._bricks

    @property
    def score(self) -> Score:
        """Get the score tracker."""
        return self._score

    def _handle_collisions(self) -> None:
        """Handle all collisions in the game."""
        # Check collision with paddle
        if detect_collision(self._ball, self._paddle):
            resolve_ball_paddle_collision(self._ball, self._paddle)
        
        # Check collision with bricks
        for brick in self._bricks:
            if detect_brick_collision(self._ball, brick):
                resolve_ball_brick_collision(self._ball, brick)
                break  # Only process first collision

    def _update_game_state(self) -> None:
        """Update the game state including score and win condition."""
        # Update score based on destroyed bricks
        self._score.update(self._bricks)

    def _check_win_condition(self) -> bool:
        """Check if the player has won the game.
        
        Returns:
            True if all bricks are destroyed, False otherwise.
        """
        return self._score.check_win_condition()

    def _check_loss_condition(self) -> bool:
        """Check if the player has lost the game.
        
        Returns:
            True if the player has lost, False otherwise.
        """
        return self._score.check_loss_condition()

    def run(self) -> None:
        """Run the main game loop.
        
        This method orchestrates the game lifecycle by updating entities,
        handling collisions, and checking win/loss conditions.
        """
        self._game_running = True
        
        while self._game_running:
            # Move the ball
            self._ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Update game state
            self._update_game_state()
            
            # Check win condition
            if self._check_win_condition():
                self._game_running = False
                break
            
            # Check loss condition
            if self._check_loss_condition():
                self._game_running = False
                break
            
            # Simple boundary checks (ball bounces off walls)
            if self._ball.x - self._ball.radius <= 0 or self._ball.x + self._ball.radius >= self._screen_width:
                self._ball.bounce(horizontal=True)
            
            if self._ball.y - self._ball.radius <= 0:
                self._ball.bounce(vertical=True)
            
            # Reset ball if it goes below the screen
            if self._ball.y > self._screen_height:
                # Reset ball to center
                self._ball = Ball(400, 300, 5, -5)
                
                # Reset paddle to center
                self._paddle = Paddle(360, 550, 80, 10)
                
                # Reset score
                self._score = Score()
                
                # Restart game loop
                self._game_running = True
                break