"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the ball, paddle,
bricks, and score objects while handling the main game loop.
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
    bricks, and score, and controls the main game loop.
    """

    def __init__(self, width: float = 800.0, height: float = 600.0) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            width: Screen width (default: 800.0)
            height: Screen height (default: 600.0)
        """
        self.width = width
        self.height = height
        
        # Initialize game entities
        self.ball = Ball(width / 2, height / 2)
        self.paddle = Paddle(width / 2, height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_width = 60.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = brick_padding
        start_y = 50.0
        
        # Create a grid of bricks
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def _handle_collisions(self) -> None:
        """Check and handle collisions between the ball and other entities."""
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_collision(self.ball, self.paddle)
            
        # Check collision with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if check_collision(self.ball, brick):
                handle_ball_collision(self.ball, brick)
                brick.destroy()
                self.score.update(10)  # Add points for destroying a brick

    def _update_game_state(self) -> None:
        """Update the game state for the current frame."""
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Check if ball went below the paddle (lose condition)
        if self.ball.y > self.height:
            # In a full implementation, this would trigger a life loss or game over
            pass

    def _check_win_condition(self) -> bool:
        """Check if the player has won the game.
        
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(not brick.exists for brick in self.bricks)

    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("win" or "loss")
        """
        # Simple game loop simulation
        # In a real implementation, this would use pygame for actual rendering and timing
        game_running = True
        
        while game_running:
            # Update game state
            self._update_game_state()
            
            # Check win condition
            if self._check_win_condition():
                return "win"
                
            # In a full implementation, we would check for loss conditions here
            # For now, we'll assume the game runs until win condition is met
            
            # Break after some iterations to prevent infinite loop in this test context
            # In a real game, this would be replaced with proper game loop timing
            break
            
        return "loss"