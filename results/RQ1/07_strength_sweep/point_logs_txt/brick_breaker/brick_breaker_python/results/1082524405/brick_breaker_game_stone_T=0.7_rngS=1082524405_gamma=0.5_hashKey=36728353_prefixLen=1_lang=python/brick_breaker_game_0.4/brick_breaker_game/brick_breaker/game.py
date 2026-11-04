"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score while handling the overall game state.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Orchestrates the main game loop and manages game entities.
    
    This class handles the coordination between the ball, paddle, bricks,
    and score systems, implementing the core game logic and state management.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width (float): Width of the game screen, defaults to 800.0
            screen_height (float): Height of the game screen, defaults to 600.0
        """
        # Game screen dimensions
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2 - 40, screen_height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Set up paddle bounds
        self.paddle.set_bounds(0, screen_width)
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Game state
        self.running = False
        
    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        # Start position for the first brick
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball and wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Ball and paddle collision
        if check_collision(self.ball.get_rect(), self.paddle.get_rect()):
            self.ball.bounce(vertical=True)
            
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.get_rect(), brick.get_rect()):
                brick.destroy()
                self.ball.bounce(vertical=True)
                break  # Only handle one collision per frame
                
    def _update_game_state(self) -> None:
        """Update the game state including score and win/loss conditions."""
        # Update score based on destroyed bricks
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win(len(self.bricks)):
            self.running = False
            
        # Check loss condition (ball falls below paddle)
        if self.ball.y > self.screen_height:
            self.running = False
            
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and runs the game loop until
        the game ends due to win or loss conditions.
        """
        # Initialize game state
        self.running = True
        self.ball.dx = 3.0  # Set initial ball velocity
        self.ball.dy = -3.0
        
        # Main game loop
        while self.running:
            # Handle collisions
            self._handle_collisions()
            
            # Update ball position
            self.ball.move()
            
            # Update game state
            self._update_game_state()
            
            # In a real implementation, this would update the display
            # For now, we just simulate the game logic
            
    def get_game_state(self) -> dict:
        """
        Get the current game state.
        
        Returns:
            dict: Dictionary containing the current game state information
        """
        return {
            "ball_position": (self.ball.x, self.ball.y),
            "paddle_position": (self.paddle.x, self.paddle.y),
            "bricks_destroyed": sum(1 for brick in self.bricks if brick.destroyed),
            "total_bricks": len(self.bricks),
            "score": self.score.get_score(),
            "is_running": self.running
        }