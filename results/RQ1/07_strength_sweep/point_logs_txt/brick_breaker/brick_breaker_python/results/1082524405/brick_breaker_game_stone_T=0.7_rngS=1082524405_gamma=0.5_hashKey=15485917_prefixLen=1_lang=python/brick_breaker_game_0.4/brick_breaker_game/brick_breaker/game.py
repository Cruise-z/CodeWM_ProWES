"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the ball, paddle,
bricks, and score while handling the main game loop.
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
    
    This class manages the game state, updates game objects, and handles
    the game loop execution.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (float): Width of the game screen, defaults to 800.0
            screen_height (float): Height of the game screen, defaults to 600.0
        """
        # Initialize game objects
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2 - 40, screen_height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Set up paddle bounds
        self.paddle.set_bounds(0, screen_width - self.paddle.width)
        
        # Create initial bricks
        self._create_bricks(screen_width, screen_height)
        
        # Set total bricks for score tracking
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        
    def _create_bricks(self, screen_width: float, screen_height: float) -> None:
        """
        Create the initial set of bricks for the game.
        
        Args:
            screen_width (float): Width of the game screen
            screen_height (float): Height of the game screen
        """
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick layout parameters
        brick_width = 75.0
        brick_height = 20.0
        padding = 5.0
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        total_width = cols * (brick_width + padding) - padding
        start_x = (screen_width - total_width) / 2
        start_y = 50.0
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + padding)
                y = start_y + row * (brick_height + padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
    def _handle_collisions(self) -> None:
        """
        Handle all collision detection and responses in the game.
        """
        # Get rectangles for collision checks
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        # Check ball-paddle collision
        if check_collision(ball_rect, paddle_rect):
            # Bounce vertically when hitting paddle
            self.ball.bounce(vertical=True)
            
        # Check ball-brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    brick.destroy()
                    self.ball.bounce(vertical=True)
                    break  # Only process one collision per frame
                    
        # Wall collisions
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= 800:
            self.ball.bounce(horizontal=True)
            
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Bottom wall (lose life)
        if self.ball.y + self.ball.radius >= 600:
            self.score.lose_life()
            # Reset ball position
            self.ball.reset_position(400, 300)
            self.ball.dx = 3.0  # Reset velocity
            self.ball.dy = -3.0
            
    def _update_game_state(self) -> None:
        """
        Update the game state including positions and score.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game this would be controlled by input)
        # For simplicity in this implementation, we'll just move it slightly
        self.paddle.move(1)  # Move right
        self.paddle.constrain_to_bounds()
        
        # Handle collisions
        self._handle_collisions()
        
        # Update score
        self.score.update(self.bricks)
        
    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: A message indicating the game has ended
        """
        self.running = True
        
        # Simple game loop for demonstration
        for _ in range(100):  # Run for 100 iterations
            if not self.running:
                break
                
            self._update_game_state()
            
            # Check win condition
            if self.score.is_win():
                return "Congratulations! You won!"
                
            # Check lose condition
            if self.score.is_game_over():
                return "Game Over! Better luck next time."
                
        return "Game ended normally"