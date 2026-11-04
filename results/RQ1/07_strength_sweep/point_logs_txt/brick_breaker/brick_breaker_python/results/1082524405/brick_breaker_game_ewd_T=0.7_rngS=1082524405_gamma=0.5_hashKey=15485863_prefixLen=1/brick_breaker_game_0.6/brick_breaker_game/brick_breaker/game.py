"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the ball, paddle,
bricks, and score systems to create a complete game experience.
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
    
    This class manages the game state, updates game entities, and handles
    the core game loop logic including collision detection and scoring.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (float): Width of the game screen, defaults to 800.0
            screen_height (float): Height of the game screen, defaults to 600.0
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2 - 40, screen_height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Setup bricks
        self._setup_bricks()
        
        # Set up initial ball velocity
        self.ball.dx = 3.0
        self.ball.dy = -3.0
        
    def _setup_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        # Set total bricks for scoring
        self.score.set_total_bricks(rows * cols)
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method continuously updates game state, handles collisions,
        and manages the game lifecycle until the game ends.
        """
        # Simple game loop - in a real implementation this would integrate
        # with pygame or similar framework for proper timing and rendering
        while not self._is_game_over():
            self._update()
            
    def _update(self) -> None:
        """
        Update all game entities and handle game logic.
        
        This method updates the ball position, checks for collisions,
        updates the score, and ensures game entities stay within bounds.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game this would respond to input)
        # For testing purposes, we'll just keep it still
        # In a real implementation, this would be controlled by player input
        
        # Check collisions with walls
        self._handle_wall_collisions()
        
        # Check collisions with paddle
        self._handle_paddle_collision()
        
        # Check collisions with bricks
        self._handle_brick_collisions()
        
        # Update score
        self.score.update(self.bricks)
        
        # Constrain paddle to screen bounds
        self.paddle.constrain_to_bounds(0, self.screen_width, 0, self.screen_height)
        
    def _handle_wall_collisions(self) -> None:
        """Handle collisions with screen boundaries."""
        # Left and right wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
            
        # Top wall collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Bottom wall collision (lose condition)
        if self.ball.y + self.ball.radius >= self.screen_height:
            # Reset ball position for simplicity in this test scenario
            self.ball.reset_position(self.screen_width / 2, self.screen_height / 2)
            self.ball.dx = 3.0
            self.ball.dy = -3.0
            
    def _handle_paddle_collision(self) -> None:
        """Handle collision between ball and paddle."""
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        if check_collision(ball_rect, paddle_rect):
            # Bounce the ball upward
            self.ball.bounce(vertical=True)
            
    def _handle_brick_collisions(self) -> None:
        """Handle collisions between ball and bricks."""
        ball_rect = self.ball.get_rect()
        
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    # Destroy the brick
                    brick.destroy()
                    # Bounce the ball
                    self.ball.bounce(vertical=True)
                    break  # Only process one collision per frame
                    
    def _is_game_over(self) -> bool:
        """
        Determine if the game is over.
        
        Returns:
            bool: True if the game is over (win or lose), False otherwise
        """
        # Check win condition
        if self.score.is_win():
            return True
            
        # Check loss condition (ball fell below paddle)
        if self.ball.y > self.screen_height:
            return True
            
        return False