"""
Game lifecycle orchestration for the Brick Breaker game.

This module defines the main Game class that coordinates the game loop,
manages game entities, and handles the overall game state.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game entities (ball, paddle, bricks), handles
    game logic (movement, collisions, scoring), and controls the main game loop.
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
        
        # Initialize game entities
        self.ball = Ball(x=screen_width / 2, y=screen_height / 2)
        self.paddle = Paddle(x=screen_width / 2 - 40, y=screen_height - 30)
        
        # Create a grid of bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score tracking
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state flags
        self.is_running = False
        self.is_won = False
        self.is_lost = False

    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        brick_width = 60.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = brick_padding
        start_y = brick_padding + 50  # Leave some space at the top
        
        # Create 5 rows of bricks
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball collision with walls
        ball_x, ball_y = self.ball.get_position()
        ball_radius = self.ball.get_radius()
        
        # Left and right wall collisions
        if ball_x - ball_radius <= 0 or ball_x + ball_radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        
        # Top wall collision
        if ball_y - ball_radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Ball collision with paddle
        paddle_x, paddle_y = self.paddle.get_position()
        paddle_width, paddle_height = self.paddle.get_dimensions()
        
        if check_collision(
            ball_x, ball_y, ball_radius,
            paddle_x, paddle_y, paddle_width, paddle_height
        ):
            self.ball.bounce(vertical=True)
        
        # Ball collision with bricks
        for brick in self.bricks:
            if not brick.is_destroyed_state():
                brick_x, brick_y = brick.get_position()
                brick_width, brick_height = brick.get_dimensions()
                
                if check_collision(
                    ball_x, ball_y, ball_radius,
                    brick_x, brick_y, brick_width, brick_height
                ):
                    brick.destroy()
                    self.ball.bounce(vertical=True)
                    break  # Only handle one collision per frame

    def _update_game_state(self) -> None:
        """Update the game state including score and win/loss conditions."""
        # Update score based on destroyed bricks
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_game_won(self.bricks):
            self.is_won = True
            self.is_running = False
        
        # Check loss condition (simplified - ball goes below paddle)
        ball_y = self.ball.get_position()[1]
        if ball_y > self.screen_height:
            self.is_lost = True
            self.is_running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and continuously updates
        the game entities until the game ends (win or lose condition).
        """
        self.is_running = True
        self.is_won = False
        self.is_lost = False
        
        while self.is_running:
            # Handle ball movement
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Update game state
            self._update_game_state()
            
            # For testing purposes, we can add a small delay or break condition
            # In a real implementation, this would be handled by pygame's event loop
            if self.is_won or self.is_lost:
                break

    def get_game_state(self) -> Tuple[bool, bool, bool]:
        """
        Get the current game state.
        
        Returns:
            Tuple[bool, bool, bool]: A tuple containing (is_running, is_won, is_lost).
        """
        return (self.is_running, self.is_won, self.is_lost)

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self.score.get_score()

    def get_bricks(self) -> List[Brick]:
        """
        Get the list of bricks in the game.
        
        Returns:
            List[Brick]: The list of brick objects.
        """
        return self.bricks

    def get_ball(self) -> Ball:
        """
        Get the ball object.
        
        Returns:
            Ball: The ball object.
        """
        return self.ball

    def get_paddle(self) -> Paddle:
        """
        Get the paddle object.
        
        Returns:
            Paddle: The paddle object.
        """
        return self.paddle