"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete game experience.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import handle_collision
from .score import Score


class Game:
    """
    Main game controller that orchestrates all game entities.
    
    This class manages the game lifecycle, including initialization,
    game loop execution, and state management.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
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
        self.paddle = Paddle(screen_width // 2 - 40, screen_height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def _handle_input(self) -> None:
        """
        Process player input for paddle movement.
        
        In a real implementation, this would read from pygame events.
        For testing purposes, we'll leave this empty.
        """
        pass

    def _update_game_state(self) -> None:
        """
        Update all game entities and handle collisions.
        
        Moves the ball, checks for collisions, and updates the game state.
        """
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        handle_collision(self.ball, self.paddle, self.bricks, self.score)
        
        # Handle wall collisions
        self._handle_wall_collisions()
        
        # Handle paddle boundary checking
        self._handle_paddle_boundaries()

    def _handle_wall_collisions(self) -> None:
        """Handle collisions with screen walls."""
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
            
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)

    def _handle_paddle_boundaries(self) -> None:
        """Ensure paddle stays within screen boundaries."""
        # Left boundary
        if self.paddle.x < 0:
            self.paddle.x = 0
        # Right boundary
        elif self.paddle.x + self.paddle.width > self.screen_width:
            self.paddle.x = self.screen_width - self.paddle.width

    def _check_game_over(self) -> bool:
        """
        Check if the game should end (win or loss condition).
        
        Returns:
            True if game is over, False otherwise
        """
        # Check for win condition
        bricks_destroyed = sum(1 for brick in self.bricks if not brick.alive)
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            return True
            
        # Check for loss condition
        if self.score.is_loss(self.ball.y, self.screen_height):
            return True
            
        return False

    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("win" or "lose")
        """
        # Game loop
        while not self._check_game_over():
            self._handle_input()
            self._update_game_state()
            
        # Determine final result
        bricks_destroyed = sum(1 for brick in self.bricks if not brick.alive)
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            return "win"
        else:
            return "lose"