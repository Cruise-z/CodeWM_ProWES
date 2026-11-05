"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates the various game entities,
and handles the overall game state management.
"""

from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game entities (ball, paddle, bricks, score)
    and controls the main game loop and state transitions.
    """

    def __init__(self, window_width: float = 800.0, window_height: float = 600.0):
        """
        Initialize the game with default window size and entities.
        
        Args:
            window_width: Width of the game window (default: 800.0)
            window_height: Height of the game window (default: 600.0)
        """
        self.window_width = window_width
        self.window_height = window_height
        
        # Initialize game entities
        self.ball = Ball(window_width / 2, window_height / 2)
        self.paddle = Paddle(window_width / 2, window_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """
        Create and position the bricks at the top of the screen.
        """
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick layout
        brick_rows = 5
        brick_cols = 10
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        brick_offset_x = (self.window_width - (brick_cols * (brick_width + brick_padding))) / 2
        brick_offset_y = 50.0
        
        # Create bricks
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Set total bricks for score tracking
        self.score.set_total_bricks(len(self.bricks))

    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        """
        # Check ball collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.window_width:
            self.ball.bounce('x')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('y')
            
        # Check ball collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_collision(self.ball, self.paddle)
            
        # Check ball collision with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                brick.destroy()
                handle_ball_collision(self.ball, brick)
                break  # Only handle first collision per frame
                
        # Update score based on destroyed bricks
        self.score.update(self.bricks)

    def _update_game_state(self) -> bool:
        """
        Update the game state and check for win/lose conditions.
        
        Returns:
            bool: True if game should continue, False if game is over
        """
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Check win condition
        if self.score.is_win():
            return False
            
        # Check lose condition (ball falls below paddle)
        if self.ball.y > self.window_height:
            return False
            
        return True

    def run(self) -> str:
        """
        Run the main game loop.
        
        This method controls the game execution flow, updating game state
        and handling the game lifecycle until the game ends.
        
        Returns:
            str: A message indicating the game result
        """
        # Game loop
        game_running = True
        while game_running:
            game_running = self._update_game_state()
            
        # Determine final result
        if self.score.is_win():
            return "Congratulations! You won!"
        else:
            return "Game Over! Try again."