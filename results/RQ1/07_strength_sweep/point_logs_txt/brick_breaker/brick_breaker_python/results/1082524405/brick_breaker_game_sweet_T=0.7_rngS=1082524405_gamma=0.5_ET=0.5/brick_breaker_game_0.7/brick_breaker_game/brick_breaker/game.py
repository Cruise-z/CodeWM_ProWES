"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the main game loop
and interactions between game entities.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score, and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks - 10 rows of 8 bricks each
        self.bricks: List[Brick] = []
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (8 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score = Score()

    def _handle_collisions(self) -> None:
        """
        Handle all collisions in the game.
        
        Checks for collisions between the ball and paddle, and between
        the ball and bricks, then responds appropriately.
        """
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check collision with bricks
        for brick in self.bricks[:]:  # Create a copy to avoid modification during iteration
            if brick.exists and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(10)  # Add points for destroying a brick

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the ball, checks for collisions, and handles boundary conditions.
        """
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Boundary checks for ball
        if self.ball.x <= self.ball.radius or self.ball.x >= self.screen_width - self.ball.radius:
            self.ball.bounce(horizontal=True)
        if self.ball.y <= self.ball.radius:
            self.ball.bounce(vertical=True)
    
    def _check_game_over(self) -> Tuple[bool, bool]:
        """
        Check if the game is over (win or loss condition).
        
        Returns:
            A tuple of (is_win, is_loss) indicating game status
        """
        # Count destroyed bricks
        bricks_destroyed = sum(1 for brick in self.bricks if not brick.exists)
        total_bricks = len(self.bricks)
        
        # Check win condition
        is_win = self.score.is_win(bricks_destroyed, total_bricks)
        
        # Check loss condition (ball falls below screen)
        is_loss = self.score.is_loss(self.ball.y, self.screen_height)
        
        return is_win, is_loss

    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("win" or "loss")
        """
        # Main game loop
        while True:
            # Update game state
            self._update_game_state()
            
            # Check if game is over
            is_win, is_loss = self._check_game_over()
            
            # Exit loop if game is over
            if is_win or is_loss:
                break
        
        # Return result
        if is_win:
            return "win"
        else:
            return "loss"