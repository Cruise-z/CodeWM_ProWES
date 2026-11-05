"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and implements the core game logic including collision handling
and scoring.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, including the ball, paddle,
    bricks, and score. It controls the main game loop and handles
    interactions between game entities.
    """

    def __init__(self, width: int = 800, height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            width: Screen width (default: 800)
            height: Screen height (default: 600)
        """
        self.width = width
        self.height = height
        
        # Initialize game entities
        self.ball = Ball(width // 2, height // 2)
        self.paddle = Paddle(width // 2, height - 50)
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 60.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (width - (8 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.lives = 3
        self.game_over = False
        self.won = False

    def _handle_collisions(self) -> None:
        """
        Handle all collisions in the game.
        
        Checks for collisions between the ball and other entities
        and responds appropriately.
        """
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_collision(self.ball, self.paddle)
            
        # Check collision with bricks
        for brick in self.bricks:
            if brick.exists and check_collision(self.ball, brick):
                handle_ball_collision(self.ball, brick)
                self.score.update(10)  # Award points for destroying brick
                
        # Check if ball went below paddle (lose a life)
        if self.ball.y > self.height:
            self.lives -= 1
            if self.lives <= 0:
                self.game_over = True
            else:
                # Reset ball position
                self.ball.x = self.width // 2
                self.ball.y = self.height // 2
                self.ball.dx = 5.0
                self.ball.dy = -5.0

    def _update_game_state(self) -> None:
        """
        Update the game state for the current frame.
        
        This includes moving entities, checking win/lose conditions,
        and handling collisions.
        """
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Check win condition
        bricks_destroyed = sum(1 for brick in self.bricks if not brick.exists)
        if self.score.is_winner(bricks_destroyed, len(self.bricks)):
            self.won = True
            self.game_over = True

    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string describing the game outcome ("win" or "lose")
        """
        # Main game loop
        while not self.game_over:
            self._update_game_state()
            
        # Return result
        if self.won:
            return "win"
        else:
            return "lose"