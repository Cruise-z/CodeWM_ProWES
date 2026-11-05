"""
Game orchestration module for the Brick Breaker game.

This module manages the game lifecycle, including initialization,
main game loop, and coordination of all game entities.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_brick_collision, resolve_collision, resolve_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, including the ball, paddle,
    bricks, and score, and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 40, screen_height - 30)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """Create the initial set of bricks at the top of the screen."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 60.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def _handle_input(self) -> None:
        """Handle user input for paddle movement."""
        # This is a simplified version - in a real pygame implementation,
        # we would check for key presses here
        pass

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the ball, checking collisions,
        and updating the score.
        """
        # Move the ball
        self.ball.move()
        
        # Check collision with walls
        if self.ball.x <= 0 or self.ball.x >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y <= 0:
            self.ball.bounce(vertical=True)
            
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            resolve_collision(self.ball, self.paddle)
            
        # Check collision with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if check_brick_collision(self.ball, brick):
                resolve_brick_collision(self.ball, brick)
                self.score.update(1)
                break  # Only handle first collision per frame

    def _check_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            True if the game should end, False otherwise
        """
        # Check win condition
        if self.score.is_win(len(self.bricks)):
            return True
            
        # Check loss condition (ball falls below paddle)
        # This is a simplified check - in a full implementation,
        # we'd check if ball.y > screen_height
        if self.ball.y > self.screen_height:
            return True
            
        return False

    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("win" or "lose")
        """
        self.running = True
        
        while self.running:
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Check if game is over
            if self._check_game_over():
                self.running = False
                
        # Determine final result
        if self.score.is_win(len(self.bricks)):
            return "win"
        else:
            return "lose"